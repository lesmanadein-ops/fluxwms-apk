package com.cip.fluxwms;

import android.os.Bundle;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        registerPlugin(FluxFilePlugin.class);
        super.onCreate(savedInstanceState);
    }
}
