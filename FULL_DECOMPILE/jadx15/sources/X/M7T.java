package X;

import android.content.Context;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M7T extends eTP {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M7T(Context context, Object obj, int i, boolean z) {
        super(context, z);
        this.$t = i;
        this.A00 = obj;
    }

    public void A01(View view) {
        Function0 function0;
        Function1 function1;
        switch (this.$t) {
            case 0:
                C3554Lux c3554Lux = (C3554Lux) this.A00;
                Set set = C3554Lux.A09;
                function0 = c3554Lux.A01;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                function0 = (Function0) this.A00;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                function1 = (Function1) this.A00;
                function1.invoke(view);
                return;
            default:
                function1 = ((C3564Lv7) this.A00).A06;
                function1.invoke(view);
                return;
        }
        function0.invoke();
    }
}
