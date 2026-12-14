DESCRIPTION = "Pervices Crimson TNG firmware source code"
AUTHOR = "Shiqi Feng <shiqi.f@pervices.com>"
SECTION = "common"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM="file://${COMMON_LICENSE_DIR}/BSD-3-Clause;md5=550794465ba0ec5312d6919e203a55f9"

SRC_URI:crimson = "file://crimson-server.service"
SRC_URI:cyan = "git://github.com/pervices/firmware.git;protocol=https;branch=master \
        file://cyan-server.service \
        file://post.service \
        "
SRC_URI:chestnut = "git://github.com/pervices/firmware.git;protocol=https;branch=master \
        file://chestnut-server.service \
        file://post.service \
        "

SRCREV = "master"

S = "${WORKDIR}/git"

inherit systemd
inherit autotools

INSANE_SKIP:${PN} = "ldflags"
FILES:${PN}:append = " ${bindir} ${systemd_unitdir}/system"

SYSTEMD_SERVICE:${PN}:crimson = "crimson-server.service"
SYSTEMD_SERVICE:${PN}:cyan = "cyan-server.service post.service"
SYSTEMD_SERVICE:${PN}:chestnut = "chestnut-server.service post.service"

# No configuration/compilation for Crimson necessary since we are only installing the systemd services
do_configure:crimson() {
    :
}

do_compile:crimson() {
    :
}

COMPILE_FLAGS:cyan = "TATE_NRNT"
COMPILE_FLAGS:chestnut = "LILY"
# Cyan/Chestnut have the same configure and compilation steps
do_configure:stratix10() {
    cd ${WORKDIR}/git
    ./autogen.sh clean
    ./autogen.sh 
}

# We don't actually want to include the server here but we do want the tools from the repo.
# TODO: Should this whole thing just be moved to our update packages completely instead?
# It would mean bigger update packages but also makes sense that it would update for anything from the firmware repo.
do_compile:stratix10() {
    cd ${WORKDIR}/git
    # Only memtool and pll_check actually need to be compiled, the rest are regular scripts
    ${CC} scripts/tate/memtool.c -o scripts/tate/memtool
    ${CC} scripts/tate/pll_check.c -o scripts/tate/pll_check -D${COMPILE_FLAGS}
    git describe --always --dirty --long >> ${PN}
}

do_install:crimson() {
    # Install systemd services
    install -d -m 0755 ${D}${systemd_unitdir}/system/
    install -m 0644 -D ${WORKDIR}/crimson-server.service ${D}${systemd_unitdir}/system/
}

do_install:stratix10() {
    install -d -m 0755 ${D}${bindir}
    # Install helper tools/scripts
    install -m 0755 -D ${WORKDIR}/git/scripts/tate/gpio_control ${D}${bindir}
    install -m 0755 -D ${WORKDIR}/git/scripts/tate/memtool ${D}${bindir}
    install -m 0755 -D ${WORKDIR}/git/scripts/tate/rfe_control ${D}${bindir}
    install -m 0755 -D ${WORKDIR}/git/scripts/tate/prog_primer ${D}${bindir}
    install -m 0755 -D ${WORKDIR}/git/scripts/tate/fpga_image_status ${D}${bindir}
    install -m 0755 -D ${WORKDIR}/git/scripts/tate/pll_check ${D}${bindir}
    install -m 0755 -D ${WORKDIR}/git/scripts/tate/buffer_lvl.sh ${D}${bindir}
    install -m 0755 -D ${WORKDIR}/git/scripts/tate/jesd_gp.sh ${D}${bindir}
    install -m 0755 -D ${WORKDIR}/git/scripts/tate/jesd_debug.sh ${D}${bindir}
    install -m 0755 -D ${WORKDIR}/git/scripts/tate/pll_check.sh ${D}${bindir}
    # Install systemd services
    install -d -m 0755 ${D}${systemd_unitdir}/system/
    install -m 0644 -D ${WORKDIR}/${MACHINE}-server.service ${D}${systemd_unitdir}/system/
    install -m 0644 -D ${WORKDIR}/post.service ${D}${systemd_unitdir}/system/
}

do_install:append:chestnut() {
    install -m 0644 -D ${WORKDIR}/chestnut-server.service ${D}/etc/systemd/system/multi-user.target.wants/chestnut-server.service
    install -m 0644 -D ${WORKDIR}/post.service ${D}/etc/systemd/system/multi-user.target.wants/post.service
}

do_package_qa() {
    echo "Success"
}
