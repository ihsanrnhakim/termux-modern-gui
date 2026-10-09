cmake_minimum_required(VERSION 3.22.1)
project(termux_emulator)

add_library(termux SHARED
    termux.c
)
