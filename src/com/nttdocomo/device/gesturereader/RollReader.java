package com.nttdocomo.device.gesturereader;

public class RollReader {
    public static RollReader getRollReader(int mode) { return new RollReader(); }
    public void start() {}
    public void recenter() {}
    public RollData getRollData() { return new RollData(); }
}
