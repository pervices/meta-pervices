DESCRIPTION = "Pervices FPGA image"
AUTHOR = "Shiqi Feng <shiqi.f@pervices.com>"
SECTION = "common"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM="file://${COMMON_LICENSE_DIR}/BSD-3-Clause;md5=550794465ba0ec5312d6919e203a55f9"
DEPENDS:${PN} = "bash"
RDEPENDS:${PN} = "bash"

# We do not include the actual FPGA images here since an update package should provide them.
# This recipe just installs the FPGA-related scripts and directory for the update package to use.
SRC_URI:crimson = "file://crimson-update.sh"
# Cyan and Chestnut share the same files so use stratix10 override
SRC_URI:stratix10 = "file://cyan-update.sh \
    file://get_chipid_temperature.sh \
    file://jesd_rst_status.sh \
    file://test_ddr.sh \
    "

FILES:${PN}:append:crimson = " ${base_libdir}/firmware/"
FILES:${PN}:append:stratix10 = " ${base_libdir}/firmware/ ${bindir}"

inherit deploy

do_install:crimson() {
    install -d -m 0755 ${D}${base_libdir}/firmware/

    install -m 0744 -D ${WORKDIR}/crimson-update.sh ${D}${base_libdir}/firmware/update.sh

    chown -R root ${D}${base_libdir}/firmware
    chgrp -R 880 ${D}${base_libdir}/firmware
    
}

do_install:stratix10() {
    install -d -m 0755 ${D}${base_libdir}/firmware/
    install -d -m 0755 ${D}${bindir}

    install -m 0744 -D ${WORKDIR}/cyan-update.sh ${D}${base_libdir}/firmware/update.sh
    install -m 0755 -D ${WORKDIR}/get_chipid_temperature.sh ${D}${bindir}
    install -m 0755 -D ${WORKDIR}/jesd_rst_status.sh ${D}${bindir}
    install -m 0755 -D ${WORKDIR}/test_ddr.sh ${D}${bindir}

    chown -R root ${D}${base_libdir}/firmware
    chgrp -R 880 ${D}${base_libdir}/firmware
    
}

do_deploy() {
    install -d ${DEPLOYDIR}
}

addtask deploy after do_install