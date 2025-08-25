package ru.profile.service;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum Reliability {
   RELIABILE ("Надежная"),
   NOT_RELIABILE ("Не надежная");

    Reliability(String s){

    }
}
