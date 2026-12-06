package X;

import com.facebook.rsys.call.gen.CallModel;

/* JADX INFO: renamed from: X.NPy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class C6653NPy extends 19T {
    public static final C6653NPy A00 = new C6653NPy();

    public C6653NPy() {
        super(CallModel.class, "inCallState", "getInCallState()I", 0);
    }

    public Object get(Object obj) {
        return Integer.valueOf(((CallModel) obj).inCallState);
    }
}
