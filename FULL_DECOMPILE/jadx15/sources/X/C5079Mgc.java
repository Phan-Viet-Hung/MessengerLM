package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mgc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5079Mgc {
    public final Context A00;
    public final Mm8 A01;
    public final Function1 A02;

    public C5079Mgc(Context context, Mm8 mm8, Function1 function1) {
        csz.A0o(mm8);
        this.A00 = context;
        this.A01 = mm8;
        this.A02 = function1;
    }

    public static final void A00(C5079Mgc c5079Mgc, C4746May c4746May, C4746May c4746May2, CharSequence charSequence, CharSequence charSequence2) {
        Dialog dialogA00 = InterfaceC6746NTp.A00.A00(c5079Mgc.A00, c4746May, c4746May2, charSequence, charSequence2);
        dialogA00.setOnDismissListener(new DialogInterfaceOnDismissListenerC5391Mnb(c5079Mgc, 4));
        dialogA00.setCancelable(false);
        dialogA00.show();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final void A01(View view, MCL mcl) throws 0Up {
        Context context;
        int i;
        switch (4HW.A03(mcl)) {
            case 0:
                return;
            case TonePalette.NEUTRAL /* 1 */:
                context = this.A00;
                i = 2132028325;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
                context = this.A00;
                i = 2132028351;
                break;
            case 4:
                context = this.A00;
                i = 2132028388;
                break;
            case 5:
                context = this.A00;
                i = 2132028378;
                break;
            case 6:
                context = this.A00;
                i = 2132028376;
                break;
            case 7:
                context = this.A00;
                i = 2132028426;
                break;
            default:
                throw 18k.A1A();
        }
        String string = context.getString(i);
        if (view != null || ((context instanceof Activity) && (view = HqA.A04((Activity) context)) != null)) {
            new MZE().A00(null, view, new NOJ(string, 17));
        }
    }
}
