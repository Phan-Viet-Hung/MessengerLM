package X;

import com.facebook.rsys.call.gen.CallModel;

/* JADX INFO: renamed from: X.NPu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class C6649NPu extends 19T {
    public static final C6649NPu A00 = new C6649NPu();

    public C6649NPu() {
        super(CallModel.class, "inCallState", "getInCallState()I", 0);
    }

    public Object get(Object obj) {
        return Integer.valueOf(((CallModel) obj).inCallState);
    }
}
