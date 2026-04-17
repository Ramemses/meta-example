FILESEXTRAPATHS:prepend := "${THISDIR}/example_2026/search:"
SUMMARY = "bitbake-layers recipe"
DESCRIPTION = "Recipe created by bitbake-layers"
LICENSE = "MIT"

S="${WORKDIR}/git"

SRC_URI = "git://github.com/Ramemses/C_progs.git;protocol=https;branch=main"
SRCREV="a03aed6fa484b363d11c9df5e2af25adb5f06eb7"


SRC_URI:append = "\
    file://0001-fix-binary-search-algorithm.patch \
"

do_configure() {
    echo "#define CONFIGURATION y" > Algoritms_and_DataStructure/Searches/binary_search.h
}