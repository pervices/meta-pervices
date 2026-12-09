DESCRIPTION = "AVRdude for communicating with ATMEL microcontrollers"
AUTHOR = "Shiqi Feng <shiqi.f@pervices.com>"
SECTION = "common"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM="file://${COMMON_LICENSE_DIR}/BSD-3-Clause;md5=550794465ba0ec5312d6919e203a55f9"
DEPENDS = "bison-native flex elfutils libusb1 libftdi hidapi"

inherit cmake gettext

SRC_URI = "git://github.com/avrdudes/avrdude.git;protocol=https;branch=main"
SRCREV = "f139b390a6821039f5e4a2693f179803a85117b0"

S = "${WORKDIR}/git"
PV = "8.3+git${SRCPV}"
