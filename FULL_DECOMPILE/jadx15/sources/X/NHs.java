package X;

import android.graphics.Bitmap;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.modularsync.bootstrap.impl.MDCoreAuthStoreCachePrewarmer;
import com.facebook.messaging.montage.data.addyours.participation.repository.AddYoursPromptEditSettingsRepositoryImpl;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.creation.model.PromptSummaryData;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NHs extends Vuz implements fum {
    public final int $t = 2;
    public int A00;
    public Object A01;
    public Object A02;
    public final boolean A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHs(FbUserSession fbUserSession, 5Bx r3, boolean z, boolean z2) {
        super(2, r3);
        this.A01 = fbUserSession;
        this.A04 = z;
        this.A03 = z2;
    }

    public final 5Bx create(Object obj, 5Bx r11) {
        switch (this.$t) {
            case 0:
                return new NHs((FbUserSession) this.A01, r11, this.A04, this.A03);
            case TonePalette.NEUTRAL /* 1 */:
                NHs nHs = new NHs((AddYoursPromptEditSettingsRepositoryImpl) this.A02, r11, this.A04, this.A03);
                nHs.A01 = obj;
                return nHs;
            default:
                return new NHs((C1746LCy) this.A02, (ImagineGeneratedMedia) this.A01, r11, this.A03, this.A04);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0168 A[Catch: all -> 0x0178, CancellationException -> 0x01dd, TryCatch #2 {CancellationException -> 0x01dd, all -> 0x0178, blocks: (B:39:0x0115, B:55:0x0161, B:56:0x0164, B:58:0x0168, B:42:0x0122, B:48:0x0144, B:50:0x014e, B:52:0x0152, B:44:0x012c), top: B:86:0x010f }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0177  */
    public final Object invokeSuspend(Object obj) {
        8WB r4;
        MDCoreAuthStoreCachePrewarmer mDCoreAuthStoreCachePrewarmer;
        1c8 r1;
        Object objA00 = obj;
        switch (this.$t) {
            case 0:
                1HI r5 = 1HI.A02;
                int i = this.A00;
                String strA00 = Nc0.A00(295);
                try {
                    if (i == 0) {
                        04M.A01(objA00);
                        r4 = (8WB) 1DJ.A06((FbUserSession) this.A01, 81954);
                        this.A02 = r4;
                        this.A00 = 1;
                        objA00 = 8WB.A00(r4, this);
                        if (objA00 == r5) {
                            return r5;
                        }
                    } else if (i == 1) {
                        r4 = (8WB) this.A02;
                        04M.A01(objA00);
                    } else if (i != 2) {
                        04M.A01(objA00);
                    } else {
                        r4 = (8WB) this.A02;
                        04M.A01(objA00);
                        if (this.A03) {
                            mDCoreAuthStoreCachePrewarmer = MDCoreAuthStoreCachePrewarmer.A00;
                            r1 = 1c8.A04;
                            this.A02 = null;
                            this.A00 = 3;
                            if (MDCoreAuthStoreCachePrewarmer.A00(mDCoreAuthStoreCachePrewarmer, r4, r1, this) == r5) {
                                return r5;
                            }
                        }
                    }
                    if (objA00 == null) {
                        1LZ.A00.w(strA00, "Thread-cache prewarm job failed: MDCore bootstrap incomplete");
                        return Unit.INSTANCE;
                    }
                    if (this.A04) {
                        MDCoreAuthStoreCachePrewarmer mDCoreAuthStoreCachePrewarmer2 = MDCoreAuthStoreCachePrewarmer.A00;
                        1c8 r0 = 1c8.A05;
                        this.A02 = r4;
                        this.A00 = 2;
                        if (MDCoreAuthStoreCachePrewarmer.A00(mDCoreAuthStoreCachePrewarmer2, r4, r0, this) == r5) {
                            return r5;
                        }
                    }
                    if (this.A03) {
                        mDCoreAuthStoreCachePrewarmer = MDCoreAuthStoreCachePrewarmer.A00;
                        r1 = 1c8.A04;
                        this.A02 = null;
                        this.A00 = 3;
                        if (MDCoreAuthStoreCachePrewarmer.A00(mDCoreAuthStoreCachePrewarmer, r4, r1, this) == r5) {
                            return r5;
                        }
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Throwable th) {
                    1LZ.A00.w(strA00, 0SF.A0b("Thread-cache prewarm job failed: ", th.getMessage()));
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                InterfaceC6766NUn interfaceC6766NUn = (InterfaceC6766NUn) this.A01;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA00);
                InterfaceC6765NUm interfaceC6765NUmDgp = interfaceC6766NUn.Dgp();
                if (interfaceC6765NUmDgp != null && interfaceC6765NUmDgp.DBa()) {
                    Dhi.A1E(((AddYoursPromptEditSettingsRepositoryImpl) this.A02).A03, Dhh.A0f(((AddYoursPromptEditSettingsRepositoryImpl) this.A02).A04, Boolean.valueOf(this.A04)), this.A03);
                }
                InterfaceC6765NUm interfaceC6765NUmDgp2 = interfaceC6766NUn.Dgp();
                return Boolean.valueOf(interfaceC6765NUmDgp2 != null && interfaceC6765NUmDgp2.DBa());
            default:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA00);
                C1746LCy c1746LCy = (C1746LCy) this.A02;
                ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) this.A01;
                ImagineGenerationImageRepository imagineGenerationImageRepository = c1746LCy.A08;
                String str = imagineGeneratedMedia.A08;
                Bitmap bitmapA00 = imagineGenerationImageRepository.A04.A00(str);
                String strA06 = bitmapA00 != null ? AbstractC5322MmR.A06(imagineGenerationImageRepository.A01, bitmapA00, str) : null;
                String str2 = ((ImagineGeneratedMedia) this.A01).A06;
                boolean z = this.A03;
                boolean z2 = this.A04;
                PromptParams promptParams = ((C1746LCy) this.A02).A0D.A0A;
                String str3 = promptParams != null ? promptParams.A00 : null;
                String str4 = imagineGeneratedMedia.A08;
                if (strA06 == null) {
                    strA06 = imagineGeneratedMedia.A0G;
                }
                String str5 = imagineGeneratedMedia.A0G;
                String str6 = imagineGeneratedMedia.A09;
                String str7 = imagineGeneratedMedia.A0C;
                String str8 = imagineGeneratedMedia.A0D;
                MCF mcf = imagineGeneratedMedia.A00;
                02y r2 = imagineGeneratedMedia.A0K;
                int iA0E = AbstractC1602L6v.A0E(r2);
                int iA0D = AbstractC1602L6v.A0D(r2);
                MGL mgl = imagineGeneratedMedia.A01;
                String str9 = c1746LCy.A0D.A0H;
                String str10 = imagineGeneratedMedia.A0F;
                String str11 = imagineGeneratedMedia.A0H;
                PromptSummaryData promptSummaryData = imagineGeneratedMedia.A02;
                SuggestionsPromptMetadata suggestionsPromptMetadata = imagineGeneratedMedia.A04;
                List listSingletonList = Collections.singletonList(new C4842McZ(mcf, mgl, promptSummaryData, suggestionsPromptMetadata != null ? suggestionsPromptMetadata.A00() : null, str4, strA06, str5, str6, str7, str8, str9, str10, str11, str3, str2, iA0E, iA0D, z, z2));
                C4367MMt c4367MMt = new C4367MMt();
                c4367MMt.A00 = listSingletonList;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                C1746LCy c1746LCy2 = (C1746LCy) this.A02;
                boolean z3 = c1746LCy2.A0B instanceof C3942M5h;
                ImagineGenerationImageRepository imagineGenerationImageRepository2 = c1746LCy2.A08;
                boolean z4 = imagineGenerationImageRepository2.A0G;
                if (z3) {
                    if (z4) {
                        imagineGenerationImageRepository2.A06.A03 = (MNV) imagineGenerationImageRepository2.A0F.getValue();
                    }
                } else if (z4) {
                    imagineGenerationImageRepository2.A06.A02 = (C4792Mbj) imagineGenerationImageRepository2.A0D.getValue();
                }
                SuggestionsPromptMetadata suggestionsPromptMetadata2 = ((ImagineGeneratedMedia) this.A01).A04;
                if (suggestionsPromptMetadata2 != null) {
                    ImagineGenerationImageRepository imagineGenerationImageRepository3 = ((C1746LCy) this.A02).A08;
                    if (imagineGenerationImageRepository3.A0G) {
                        imagineGenerationImageRepository3.A06.A04 = suggestionsPromptMetadata2;
                    }
                }
                C1746LCy c1746LCy3 = (C1746LCy) this.A02;
                C3946M5l c3946M5l = new C3946M5l();
                c3946M5l.A00 = c4367MMt;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                C1746LCy.A06(c1746LCy3, c3946M5l);
                break;
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHs(C1746LCy c1746LCy, ImagineGeneratedMedia imagineGeneratedMedia, 5Bx r4, boolean z, boolean z2) {
        super(2, r4);
        this.A02 = c1746LCy;
        this.A01 = imagineGeneratedMedia;
        this.A03 = z;
        this.A04 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHs(AddYoursPromptEditSettingsRepositoryImpl addYoursPromptEditSettingsRepositoryImpl, 5Bx r3, boolean z, boolean z2) {
        super(2, r3);
        this.A02 = addYoursPromptEditSettingsRepositoryImpl;
        this.A04 = z;
        this.A03 = z2;
    }
}
