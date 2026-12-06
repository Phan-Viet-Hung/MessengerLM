package X;

import com.facebook.rsys.call.gen.CallModel;

/* JADX INFO: renamed from: X.NPx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class C6652NPx extends 19T {
    public static final C6652NPx A00 = new C6652NPx();

    public C6652NPx() {
        super(CallModel.class, "inCallState", "getInCallState()I", 0);
    }

    public Object get(Object obj) {
        return Integer.valueOf(((CallModel) obj).inCallState);
    }
}
