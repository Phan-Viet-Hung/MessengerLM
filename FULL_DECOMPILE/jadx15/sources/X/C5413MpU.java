package X;

import android.graphics.RectF;
import android.text.Editable;
import android.text.NoCopySpan;
import android.text.TextWatcher;
import android.widget.TextView;
import app.hushmessenger.extension.TonePalette;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: renamed from: X.MpU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5413MpU implements NoCopySpan, TextWatcher {
    public final int $t;
    public final Object A00;

    @NeverInline
    public C5413MpU(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int i;
        String string;
        switch (this.$t) {
            case 0:
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(editable);
                NTD ntd = ((C3657Lwd) this.A00).A02;
                if (ntd != null) {
                    ntd.Eyj(editable.toString());
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(editable);
                L8W.A04((2Vu) this.A00, editable, 41);
                break;
            case 3:
                C4355MMf c4355MMf = ((C2931Lkt) this.A00).A02;
                if (editable == null || (string = editable.toString()) == null) {
                    string = "";
                }
                c4355MMf.A01(string);
                break;
            case 4:
                TextView textView = (TextView) this.A00;
                if (editable != null) {
                    i = editable.length() == 0 ? 8388627 : 17;
                }
                textView.setGravity(i);
                break;
            case 5:
                4HW.A1R(this.A00);
                break;
            default:
                if (editable != null) {
                    ((C3537Lug) this.A00).A02.A0A(4HW.A12(editable));
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String string;
        if (this.$t == 0) {
            if (charSequence == null || (string = charSequence.toString()) == null) {
                string = "";
            }
            C3519LuO c3519LuO = (C3519LuO) this.A00;
            RectF rectF = C3519LuO.A09;
            ((LD4) c3519LuO.A01.A00.A02.getValue()).A02 = string;
        }
    }
}
