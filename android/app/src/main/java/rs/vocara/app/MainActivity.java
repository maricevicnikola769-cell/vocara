package rs.vocara.app;

import android.os.Bundle;
import android.view.View;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            getBridge().getWebView().setOverScrollMode(View.OVER_SCROLL_NEVER);
        } catch (Exception e) { }
    }
}
