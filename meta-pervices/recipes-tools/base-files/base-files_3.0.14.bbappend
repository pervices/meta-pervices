FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}-${PV}:"
SRC_URI:append = " file://hostname-crimson \
        file://hostname-cyan \
        file://hostname-chestnut \
        "

do_install:append () {
    # Remove existing symlinks so we can support persistent boot logs
    rm ${D}${localstatedir}/log
    rm ${D}${localstatedir}/tmp
    install -d -m 1777 ${D}${localstatedir}/tmp
    install -d -m 0755 ${D}${localstatedir}/log
    install -m 0644 ${WORKDIR}/hostname-${MACHINE} ${D}${sysconfdir}/hostname
    # base-files gives 755 perms by default so set to 750 here
    install -d -m 0750 ${D}/home/root
}

