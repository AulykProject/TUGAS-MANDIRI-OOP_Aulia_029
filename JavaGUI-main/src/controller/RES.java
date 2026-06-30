/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author USER
 */
package controller;

public class RES {
    public String msg;
    public int code;

    // Konstruktor kalau mau kirim pesan dan kode sekaligus
    public RES(String msg, int code) {
        this.msg = msg;
        this.code = code;
    }

    // Konstruktor kosong (biar nggak error pas dipanggil tanpa isi)
    public RES() {
        this.msg = "";
        this.code = 0;
    }
}

