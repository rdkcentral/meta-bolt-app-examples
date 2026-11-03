SUMMARY = "Firebolt platform health-check native test application"
DESCRIPTION = "Native C++ test application for validating Firebolt platform contracts"
HOMEPAGE = "https://github.com/vaisakh806/firebolt-platform-healthcheck"
LICENSE = "CLOSED"

PV = "0.1.0"
PR = "r0"

SRC_URI = "git://github.com/vaisakh806/firebolt-platform-healthcheck.git;protocol=https;branch=main"
SRCREV = "a43f0035fd4cea7141ccac75ee7037ed8c23b600"
S = "${WORKDIR}/git"

inherit cmake pkgconfig

DEPENDS = "essos firebolt-cpp-client virtual/egl virtual/libgles2"

EXTRA_OECMAKE += " \
    -DFIREBOLT_TEST_BUILD_TESTS=OFF \
    -DFIREBOLT_TEST_ENABLE_RDK=ON \
"

do_install:append() {
    install -D -m 0755 ${B}/src/app/firebolt_test_app ${D}${bindir}/firebolt_test_app
}

FILES:${PN} += "${bindir}/firebolt_test_app"
