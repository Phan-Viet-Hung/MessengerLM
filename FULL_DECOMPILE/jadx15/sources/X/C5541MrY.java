package X;

import android.os.Handler;
import com.facebook.common.callercontext.CallerContext;
import java.util.List;

/* JADX INFO: renamed from: X.MrY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5541MrY implements fno {
    public static final CallerContext A08 = CallerContext.A0A("TranslationInstantFeedbackHelper");
    public int A00;
    public int A01;
    public int A02;
    public Handler A03;
    public FtQ A04;
    public Fql A05;
    public MMk A06;
    public 1PS A07;

    public /* synthetic */ void EPC(List list) {
    }

    public /* synthetic */ void Etr(String str) {
    }

    public void FDa(boolean z) {
        this.A03.post(new RunnableC6295N9w(this, z));
    }
}
