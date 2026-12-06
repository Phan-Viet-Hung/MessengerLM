package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.ui.media.attachments.model.MediaResource;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MvH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5771MvH implements cPD {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C3690LxA A01;
    public final /* synthetic */ Set A02;

    public C5771MvH(Context context, C3690LxA c3690LxA, Set set) {
        this.A02 = set;
        this.A01 = c3690LxA;
        this.A00 = context;
    }

    public void AZY(Sdw sdw, String[] strArr) {
    }

    public void ELb() {
    }

    public void ERS() {
        Function0 function0 = this.A01.A05;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public void EUQ(String str) {
        csz.A0n(str);
        C4688MZu c4688MZu = this.A01.A03;
        if (c4688MZu.A03) {
            c4688MZu.A00(str);
        }
    }

    public void EX5() {
    }

    public void Ed2(Intent intent) {
    }

    public void Efh() {
    }

    public void Efi() {
    }

    public void Efj(String str) {
        C4688MZu c4688MZu = this.A01.A03;
        if (c4688MZu.A03) {
            if (str == null) {
                str = this.A00.getString(2132030414);
            }
            c4688MZu.A00(str);
        }
    }

    public void EkP(MediaResource mediaResource) {
        Integer num;
        String strValueOf = String.valueOf(mediaResource.A09);
        Uri uri = mediaResource.A0G;
        String path = uri != null ? uri.getPath() : null;
        Uri uri2 = mediaResource.A0H;
        int iOrdinal = mediaResource.A0R.ordinal();
        if (iOrdinal != 0) {
            num = iOrdinal != 1 ? 0Rv.A0C : 0Rv.A01;
        } else {
            num = 0Rv.A00;
        }
        C4807Mbz c4807Mbz = new C4807Mbz(uri2, num, Integer.valueOf(mediaResource.A04), Integer.valueOf(mediaResource.A00), strValueOf, path);
        Set set = this.A02;
        if (set.contains(c4807Mbz)) {
            set.remove(c4807Mbz);
        } else if (set.size() < this.A01.A00) {
            set.add(c4807Mbz);
        }
        this.A01.A06.invoke(QJb.A1O(set));
    }

    public void EoZ(boolean z) {
    }

    public void Eoa(boolean z) {
    }

    public /* bridge */ void Eqs() {
    }

    public void F4h() {
    }

    public void F6D(bD7 bd7, MediaResource mediaResource) {
        Integer num;
        String strValueOf = String.valueOf(mediaResource.A09);
        Uri uri = mediaResource.A0G;
        String path = uri != null ? uri.getPath() : null;
        Uri uri2 = mediaResource.A0H;
        int iOrdinal = mediaResource.A0R.ordinal();
        if (iOrdinal != 0) {
            num = iOrdinal != 1 ? 0Rv.A0C : 0Rv.A01;
        } else {
            num = 0Rv.A00;
        }
        C4807Mbz c4807Mbz = new C4807Mbz(uri2, num, Integer.valueOf(mediaResource.A04), Integer.valueOf(mediaResource.A00), strValueOf, path);
        Set set = this.A02;
        set.add(c4807Mbz);
        this.A01.A06.invoke(QJb.A1O(set));
    }

    public /* bridge */ void F8U(boolean z) {
    }

    public void FBG() {
    }
}
