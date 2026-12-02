SUMMARY = "Intel Remote System Update Tool"
HOMEPAGE = "https://github.com/altera-opensource/intel-rsu"
SECTION = "intel-rsu"
LICENSE = "GPLv2+"
LIC_FILES_CHKSUM = "file://etc/qspi.rc;md5=4bc6d60efb3e09b02fee0d2ff2a52152"

DEPENDS = "zlib"
RDEPENDS_${PN} = "bash"

PV = "1.0+git${SRCPV}"

S = "${WORKDIR}/git"

SRC_URI = "git://github.com/altera-opensource/intel-rsu.git;protocol=http;branch=master \
           file://0001-Add-missing-soname-to-library-make-symlink-relative.patch \
           file://0002-Add-header-install.patch \
           file://0003-Add-link-dependency-on-libz.patch \
           file://0004-Adapt-makefile-for-Yocto-recipe.patch \
           file://0005-Adapt-the-rsu_client-makefile-for-Yocto.patch \
           file://qspi.sh \
           "
SRCREV = "f6e0f1e15e8e77c0c1150e2df34a13d9a5bd9771"

LIBRSU_VER = "0"

FILES_${PN} = "/home/root /etc /usr/bin /usr/lib/* /include/*"
FILES_${PN}-dbg = "/home/root/.debug /etc/.debug"

do_compile () {
    export EXTRA_LDFLAGS="${LDFLAGS}"
    oe_runmake -C lib
    oe_runmake -C example
}

do_install() {
    cd ${S}
    export INSTALL_PATH="${D}/usr/lib"
    export INSTALL_HDR_PATH="${D}/include"
    export INSTALL_BIN_PATH="${D}/home/root"
    export INSTALL_ETC_PATH="${D}/etc"
    
    install -d ${INSTALL_PATH}
    install -d ${INSTALL_HDR_PATH}
    install -m 0755 lib/librsu.so ${INSTALL_PATH}/librsu.so.${LIBRSU_VER}
    install -m 0755 include/librsu.h ${INSTALL_HDR_PATH}/librsu.h
    cd ${INSTALL_PATH}
    ln -s librsu.so.${LIBRSU_VER} librsu.so

    install -d ${INSTALL_BIN_PATH}
    install -d ${INSTALL_ETC_PATH}
    oe_runmake -C ${S}/example install
    install -m 0755 ${S}/etc/qspi.rc ${D}/etc/librsu.rc
    install -m 0755 ${S}/example/rsu_client ${INSTALL_BIN_PATH}/rsu_client
    install -m 0755 -D ${WORKDIR}/qspi.sh ${D}${bindir}
}
