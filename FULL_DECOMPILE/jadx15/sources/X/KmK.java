package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KmK extends Vuw implements 1X4 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ 1CW $folderName;
    public final /* synthetic */ boolean $isFromNotification;
    public final /* synthetic */ String $requestId;
    public final /* synthetic */ ImmutableSet $selectedKeys;
    public final /* synthetic */ int $unreadThreadCount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KmK(Context context, FbUserSession fbUserSession, 1CW r4, ImmutableSet immutableSet, String str, int i, boolean z) {
        super(5);
        this.$fbUserSession = fbUserSession;
        this.$context = context;
        this.$folderName = r4;
        this.$isFromNotification = z;
        this.$selectedKeys = immutableSet;
        this.$unreadThreadCount = i;
        this.$requestId = str;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zA1V = 001.A1V(obj);
        HqD.A1O(obj2, obj3);
        HqD.A1O(obj4, obj5);
        22Q.A02(this.$context, false);
        FbUserSession fbUserSession = this.$fbUserSession;
        1CW r5 = this.$folderName;
        boolean z = this.$isFromNotification;
        ImmutableList immutableListAsList = this.$selectedKeys.asList();
        csz.A0a(immutableListAsList);
        int i = this.$unreadThreadCount;
        String str = this.$requestId;
        if (1CW.A01.contains(r5)) {
            190.A03(100337);
            HDV.A04(z ? 3Wu.A01 : 3Wu.A02, fbUserSession, r5, immutableListAsList, str, i);
        }
        Jxf.A01(zA1V ? JGl.A02 : JGl.A01, this.$fbUserSession, 3W3.A03, this.$folderName, this.$selectedKeys);
        return Unit.INSTANCE;
    }
}
