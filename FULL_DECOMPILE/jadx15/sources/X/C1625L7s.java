package X;

import com.facebook.rsys.call.gen.CallModel;

/* JADX INFO: renamed from: X.L7s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class C1625L7s extends 19T {
    public static final C1625L7s A00 = new C1625L7s();

    public C1625L7s() {
        super(CallModel.class, "inCallState", "getInCallState()I", 0);
    }

    public Object get(Object obj) {
        return Integer.valueOf(((CallModel) obj).inCallState);
    }
}
