DESCRIPTION = "Pervices SDR webserver and GUI source code"
AUTHOR = "Shiqi Feng <shiqi.f@pervices.com>"
SECTION = "common"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM="file://${COMMON_LICENSE_DIR}/BSD-3-Clause;md5=550794465ba0ec5312d6919e203a55f9"

COMPATIBLE_MACHINE = '(crimson|cyan)'

# WEBSERVER_HDR_BUILD = "1" will build the HDR webserver instead of regular
WEBSERVER_HDR_BUILD ??= "0"

SRC_URI:prepend += "git://github.com/pervices/webserver.git;protocol=https;branch=master \
                   "
SRC_URI:crimson += "file://crimson-website.service \
                    file://crimson-sdr.conf \
                   "
SRC_URI:cyan += "file://cyan-website.service \
                 file://cyan-sdr.conf \
                "

SRC_URI:append:cyan = " ${@bb.utils.contains('WEBSERVER_HDR_BUILD', '1', 'file://cyan-website-hdr/lib/systemd/system/cyan-website-hdr.service \
        file://cyan-website-hdr/lib/systemd/system/cyan-hdr.service \
        file://cyan-website-hdr/usr/bin/hdr_gpio_symlinks.sh \
        file://cyan-website-hdr/etc/sdr.conf', '', d)}"

SRCREV = "master"
BRANCH = "master"

# Determine source directory to build webserver from
MACHINE_DIR = "${@bb.utils.contains('WEBSERVER_HDR_BUILD', '1', 'webserver-tate-HDR', '${MACHINE}', d)}"
S = "${WORKDIR}/git/${MACHINE_DIR}"

RDEPENDS:${PN} = "nodejs tcl"
FILES:${PN} += "${systemd_unitdir}/system ${sysconfdir}"
FILES:${PN}:append:cyan = " ${@bb.utils.contains('WEBSERVER_HDR_BUILD', '1', '${bindir}', '', d)}"

SYSTEMD_SERVICE:${PN}:crimson = "crimson-website.service"
# Do not enable cyan-webserver by default. Uncomment below if you want it enabled by default instead.
#SYSTEMD_SERVICE:${PN}:cyan = "cyan-website.service"
#SYSTEMD_SERVICE_${PN} = "cyan-website-hdr.service cyan-hdr.service"

inherit systemd npm-install-global allarch
do_install:append() {
    export HDR_BUILD="${@bb.utils.contains('WEBSERVER_HDR_BUILD', '1', '1', '0', d)}"
    install -d -m 0755 ${D}${systemd_unitdir}/system/
    if [[ "${HDR_BUILD}" = "1" ]]; then
        install -d -m 0755 ${D}${sysconfdir}/cyan/
        install -d -m 0755 ${D}${bindir}

        install -m 0644 -D ${WORKDIR}/cyan-website-hdr/lib/systemd/system/cyan-website-hdr.service ${D}${systemd_unitdir}/system/
        install -m 0644 -D ${WORKDIR}/cyan-website-hdr/lib/systemd/system/cyan-hdr.service ${D}${systemd_unitdir}/system/
        install -m 0755 -D ${WORKDIR}/cyan-website-hdr/usr/bin/hdr_gpio_symlinks.sh ${D}${bindir}
        install -m 0644 -D ${WORKDIR}/cyan-website-hdr/etc/sdr.conf ${D}${sysconfdir}/sdr_hdr.conf
        ln -s /usr/lib/node_modules/cyan-webserver-hdr/public/js/jquery-1.11.2.min.js ${D}${libdir}/node_modules/cyan-webserver-hdr/public/js/jquery.min.js
        chown -R root ${D}${libdir}/node_modules/cyan-webserver-hdr
        cd ${WORKDIR}/git && git describe --tags --always --dirty --long >> ${D}${sysconfdir}/cyan/${PN}
    else
        install -m 0644 -D ${WORKDIR}/${MACHINE}-website.service ${D}${systemd_unitdir}/system/
        install -m 0644 -D ${WORKDIR}/${MACHINE}-sdr.conf ${D}${sysconfdir}/sdr.conf
        ln -s /usr/lib/node_modules/${MACHINE}-webserver/public/js/jquery-1.11.2.min.js ${D}${libdir}/node_modules/${MACHINE}-webserver/public/js/jquery.min.js
        chown -R root ${D}${libdir}/node_modules/${MACHINE}-webserver
    fi
}