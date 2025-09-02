package ru.profile.model;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum Reliability {
   RELIABILE ("Надежная"),
   NOT_RELIABILE ("Не надежная");

    Reliability(String s){

    }
}
