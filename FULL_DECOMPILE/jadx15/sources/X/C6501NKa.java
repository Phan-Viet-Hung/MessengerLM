package X;

import android.content.Context;
import java.util.BitSet;
import java.util.HashMap;
import kotlin.Unit;

/* JADX INFO: renamed from: X.NKa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class C6501NKa extends ct3 implements 1X4 {
    public static final C6501NKa A00 = new C6501NKa();

    public C6501NKa() {
        super(5, MI8.class, "launchStyleAndFitPrompt", "launchStyleAndFitPrompt(Landroid/content/Context;Lcom/meta/foa/session/FoaUserSession;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", 1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        Context context = (Context) obj;
        InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) obj2;
        18n.A1B(context, interfaceC6707NSb, obj3, obj4);
        csz.A0h(obj5);
        Srv srvA00 = UNY.A00(context, interfaceC6707NSb);
        HashMap mapA12 = 001.A12();
        HashMap mapA13 = 001.A12();
        new BitSet(0);
        mapA12.put(000.A00(571), obj3);
        mapA12.put(css.A00(66), obj4);
        mapA12.put("category", obj5);
        4HY.A0I((VjX) null, "com.bloks.www.payment.mft.wallet.autofill.style_and_fit.launch", mapA12, mapA13).A00(context, srvA00);
        return Unit.INSTANCE;
    }
}
