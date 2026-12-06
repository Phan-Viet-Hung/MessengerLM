package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnel;
import com.meta.metaai.aistudio.home.model.AiStudioHomeParams;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasIcebreakersViewModel;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URL;
import kotlin.Unit;

/* JADX INFO: renamed from: X.NGm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6441NGm extends Vuz implements fum {
    public final int $t;
    public int A00;
    public final Object A01;
    public final String A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6441NGm(Object obj, String str, String str2, 5Bx r5, int i) {
        super(2, r5);
        this.$t = i;
        this.A01 = obj;
        this.A03 = str;
        this.A02 = str2;
    }

    public final 5Bx create(Object obj, 5Bx r8) {
        Object obj2;
        String str;
        String str2;
        int i;
        switch (this.$t) {
            case 0:
                obj2 = this.A01;
                str2 = this.A03;
                str = this.A02;
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                obj2 = this.A01;
                str = this.A02;
                str2 = this.A03;
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str2 = this.A03;
                obj2 = this.A01;
                str = this.A02;
                i = 2;
                break;
            case 3:
                obj2 = this.A01;
                str = this.A02;
                str2 = this.A03;
                i = 3;
                break;
            default:
                obj2 = this.A01;
                str = this.A02;
                str2 = this.A03;
                i = 4;
                break;
        }
        return new C6441NGm(obj2, str2, str, r8, i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x0133  */
    public final Object invokeSuspend(Object obj) throws Exception {
        1HI r0;
        Object objA02;
        switch (this.$t) {
            case 0:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                File fileAt7 = 1P6.A00(((C4324MKv) this.A01).A00).At7((23H) null, MVH.A00);
                if (!fileAt7.exists()) {
                    fileAt7.mkdir();
                }
                File file = new File(fileAt7, this.A03);
                if (file.exists()) {
                    return file;
                }
                InputStream inputStreamOpenStream = new URL(this.A02).openStream();
                csz.A0p(inputStreamOpenStream);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        QJx.A00(inputStreamOpenStream, fileOutputStream);
                        fileOutputStream.close();
                        inputStreamOpenStream.close();
                        return file;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            ct0.A00(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        ct0.A00(inputStreamOpenStream, th3);
                        throw th4;
                    }
                }
            case TonePalette.NEUTRAL /* 1 */:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) this.A01;
                C5166Mi5 c5166Mi5 = metaAiRsysSdkRealTimeSession.A0C;
                String str = this.A02;
                String str2 = this.A03;
                csz.A0n(str);
                csz.A0q(str2, 1);
                FeE feE = new FeE(str, str2, 2);
                Db7 db7 = c5166Mi5.A0D;
                if (db7 != null) {
                    feE.invoke(db7);
                } else {
                    C5024MfZ.A00(4de.A00, c5166Mi5, feE, "SendPrompt called before call object is available. Caching the action to execute later");
                }
                ConnectFunnel.CProxy.annotateMultipleTyped(metaAiRsysSdkRealTimeSession.A0G, 4NS.A0D(02y.A01(7Br.A0v(40), str2)), (java.util.Map) null, (java.util.Map) null);
                4de.A00.A03("MetaAiRsysSdkRealTimeSession", "Speech prompt sent", (Throwable) null);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                r0 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    String str3 = this.A03;
                    boolean zEquals = "RECENTS_SECTION_ID".equals(str3);
                    C1737LCi c1737LCi = (C1737LCi) this.A01;
                    C5335Mmf c5335Mmf = c1737LCi.A01;
                    if (zEquals) {
                        AiStudioHomeParams aiStudioHomeParams = c1737LCi.A02;
                        MBW mbw = aiStudioHomeParams.A05;
                        String str4 = aiStudioHomeParams.A06;
                        String str5 = this.A02;
                        this.A00 = 1;
                        objA02 = C5335Mmf.A01(c5335Mmf, mbw, str4, str5, this, false);
                    } else {
                        Integer numA0v = 7Br.A0v(10);
                        String str6 = c1737LCi.A02.A06;
                        String str7 = this.A02;
                        boolean zA00 = AbstractC4945MeF.A00();
                        boolean zA01 = AbstractC4945MeF.A01();
                        this.A00 = 2;
                        objA02 = C5335Mmf.A02(c5335Mmf, numA0v, str3, str6, str7, this, false, false, zA00, zA01);
                    }
                    if (objA02 == r0) {
                        return r0;
                    }
                } else {
                    04M.A01(obj);
                }
                return Unit.INSTANCE;
            case 3:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                CanvasIcebreakersViewModel canvasIcebreakersViewModel = (CanvasIcebreakersViewModel) this.A01;
                CanvasIcebreakersViewModel.A02(canvasIcebreakersViewModel, canvasIcebreakersViewModel.A05, this.A02, this.A03);
                return Unit.INSTANCE;
            default:
                r0 = 1HI.A02;
                int i = this.A00;
                if (i != 0) {
                    if (i == 1) {
                        04M.A01(obj);
                    } else {
                        04M.A01(obj);
                    }
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                this.A00 = 1;
                if (1yl.A01(this, 50L) == r0) {
                    return r0;
                }
                3CK r1 = 1GE.A00;
                4Di r2 = 1vc.A00;
                C6441NGm c6441NGm = new C6441NGm(this.A01, this.A03, this.A02, null, 3);
                this.A00 = 2;
                objA02 = 1G9.A00(this, r2, c6441NGm);
                if (objA02 == r0) {
                    return r0;
                }
                return Unit.INSTANCE;
        }
    }
}
