package X;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.provider.Settings;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MkU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5244MkU {
    public static C5244MkU A06;
    public int A00;
    public Context A01;
    public ContentObserver A02;
    public AudioManager A03;
    public List A04;
    public 0V3 A05;

    public static final C5244MkU A00(Context context) {
        csz.A0n(context);
        C5244MkU c5244MkU = A06;
        if (c5244MkU != null) {
            return c5244MkU;
        }
        C5244MkU c5244MkU2 = new C5244MkU();
        c5244MkU2.A01 = context;
        c5244MkU2.A03 = (AudioManager) AbstractC1602L6v.A12(context);
        c5244MkU2.A00 = -1;
        c5244MkU2.A05 = C1618L7l.A02(0Rv.A01, c5244MkU2, 90);
        List listSynchronizedList = Collections.synchronizedList(001.A0z());
        csz.A0a(listSynchronizedList);
        c5244MkU2.A04 = listSynchronizedList;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        A06 = c5244MkU2;
        return c5244MkU2;
    }

    public static final void A01(C5244MkU c5244MkU) {
        boolean z;
        int streamVolume = c5244MkU.A03.getStreamVolume(3);
        if (!A02(c5244MkU)) {
            int i = c5244MkU.A00;
            if (i != -1 && streamVolume > i) {
                z = true;
                c5244MkU.A05(z);
            }
        } else if (streamVolume == c5244MkU.A03.getStreamMinVolume(3)) {
            z = false;
            c5244MkU.A05(z);
        }
        c5244MkU.A00 = streamVolume;
    }

    public static boolean A02(C5244MkU c5244MkU) {
        return ((AtomicBoolean) c5244MkU.A05.getValue()).get();
    }

    public final void A03(InterfaceC6709NSd interfaceC6709NSd) {
        this.A04.add(interfaceC6709NSd);
        if (this.A04.isEmpty() || this.A02 != null) {
            return;
        }
        this.A02 = new YtS(001.A07(), this, 7);
        A01(this);
        ContentObserver contentObserver = this.A02;
        if (contentObserver != null) {
            this.A01.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, contentObserver);
        }
    }

    public final void A04(InterfaceC6709NSd interfaceC6709NSd) {
        ContentObserver contentObserver;
        csz.A0n(interfaceC6709NSd);
        this.A04.remove(interfaceC6709NSd);
        if (!this.A04.isEmpty() || (contentObserver = this.A02) == null) {
            return;
        }
        this.A01.getContentResolver().unregisterContentObserver(contentObserver);
        this.A02 = null;
    }

    public final void A05(boolean z) {
        if (z != A02(this)) {
            ((AtomicBoolean) this.A05.getValue()).set(z);
            if (z && this.A03.getStreamVolume(3) == this.A03.getStreamMinVolume(3)) {
                this.A03.setStreamVolume(3, this.A03.getStreamMinVolume(3) + 1, 0);
            }
            Iterator it = this.A04.iterator();
            while (it.hasNext()) {
                ((InterfaceC6709NSd) it.next()).EOw(A02(this));
            }
        }
    }
}
