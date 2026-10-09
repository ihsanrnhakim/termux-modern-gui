cmake_minimum_required(VERSION 3.22.1)
project(termux_app)

enable_language(C ASM)

add_library(termux-bootstrap SHARED
    termux-bootstrap-zip.S
    termux-bootstrap.c
)

target_include_directories(termux-bootstrap PRIVATE ${CMAKE_CURRENT_SOURCE_DIR})
