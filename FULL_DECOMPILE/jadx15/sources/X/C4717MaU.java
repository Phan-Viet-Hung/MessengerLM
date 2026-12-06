package X;

import android.app.Application;
import com.meta.metaai.imagine.creation.impl.data.EmuFlashRepository;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MaU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4717MaU {
    public int A00;
    public final EmuFlashRepository A01;
    public final C4649MXx A02;
    public final Yoq A03;
    public final Fuk A04;
    public final Application A05;
    public final C5310MmB A06;
    public final ImagineNetworkService A07;
    public final ConcurrentLinkedQueue A08;
    public final 5zU A09;

    public C4717MaU(Application application, C5310MmB c5310MmB, ImageAspectRatio imageAspectRatio, ImagineNetworkService imagineNetworkService, 5zU r8) {
        7Bs.A1O(application, imagineNetworkService, c5310MmB);
        this.A05 = application;
        this.A07 = imagineNetworkService;
        this.A09 = r8;
        this.A06 = c5310MmB;
        M5I m5i = new M5I();
        EmuFlashRepository emuFlashRepository = new EmuFlashRepository();
        emuFlashRepository.A00 = application;
        emuFlashRepository.A04 = imagineNetworkService;
        emuFlashRepository.A03 = imageAspectRatio;
        emuFlashRepository.A01 = c5310MmB;
        emuFlashRepository.A02 = m5i;
        application.registerComponentCallbacks(m5i);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = emuFlashRepository;
        this.A02 = new C4649MXx();
        this.A00 = 1Zw.A05(1KD.A00, 1Zw.A0G(Integer.MAX_VALUE));
        3Bf r0 = 3Bd.A00((Object) null);
        this.A03 = r0;
        this.A04 = r0;
        this.A08 = new ConcurrentLinkedQueue();
    }

    public final void A00() {
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = this.A08;
            if (concurrentLinkedQueue.isEmpty()) {
                this.A00 = 1Zw.A05(1KD.A00, 1Zw.A0G(Integer.MAX_VALUE));
                this.A03.Fpa((Object) null);
                this.A01.A02.A00.evictAll();
                return;
            }
            Object objRemove = concurrentLinkedQueue.remove();
            csz.A0a(objRemove);
            ((5Jf) objRemove).AUe((CancellationException) null);
        }
    }

    public final void A01(String str, String str2) {
        if (QJX.A19(str)) {
            A00();
            return;
        }
        if (str.length() >= 7) {
            int i = this.A00;
            MOH moh = new MOH();
            moh.A01 = str;
            moh.A00 = i;
            moh.A02 = str2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            M5I m5i = this.A01.A02;
            MOG mog = (MOG) m5i.A00.get(moh);
            if (mog != null) {
                if (!mog.A01.isRecycled()) {
                    while (!AbstractC1601L6u.A1b(mog, this.A03)) {
                    }
                    C4649MXx c4649MXx = this.A02;
                    int iIncrementAndGet = c4649MXx.A01.incrementAndGet();
                    AtomicInteger atomicInteger = c4649MXx.A00;
                    if (iIncrementAndGet > atomicInteger.get()) {
                        atomicInteger.set(iIncrementAndGet);
                        return;
                    }
                    return;
                }
                m5i.A00.remove(moh);
            }
            5zU r4 = this.A09;
            3CK r0 = 1GE.A00;
            this.A08.add(1G9.A04(7Mr.A01, new NHp(moh, this, (5Bx) null, 6), r4));
        }
    }
}
