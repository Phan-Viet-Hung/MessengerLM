package X;

import android.app.Application;
import android.graphics.Bitmap;
import android.net.Uri;
import app.hushmessenger.extension.TonePalette;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.wearable.companion.silverstone.gallery.aieditor.common.GenAIWearableMediaInfo;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.video.data.ImagineVideoRepository;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.imagine.video.model.ImagineVideoPromptPiece;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NH4 extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final String A06;
    public final String A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NH4(Object obj, Object obj2, String str, String str2, String str3, 5Bx r7, int i) {
        super(2, r7);
        this.$t = i;
        this.A04 = obj2;
        this.A05 = str;
        this.A06 = str2;
        this.A07 = str3;
        this.A03 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final 5Bx create(Object obj, 5Bx r10) throws 0S4 {
        Object obj2;
        String str;
        Object obj3;
        String str2;
        String str3;
        int i;
        switch (this.$t) {
            case 0:
                obj2 = this.A04;
                str2 = this.A05;
                str = this.A06;
                str3 = this.A07;
                obj3 = this.A03;
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                obj2 = this.A04;
                str = this.A06;
                obj3 = this.A03;
                str2 = this.A05;
                str3 = this.A07;
                i = 1;
                break;
            default:
                super/*X.5oG*/.create(obj, r10);
                throw 0S4.createAndThrow();
        }
        return new NH4(obj3, obj2, str2, str, str3, r10, i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
                return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
            default:
                return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:137:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:140:0x030a  */
    /* JADX WARN: Code duplicated, block: B:142:0x0313  */
    /* JADX WARN: Code duplicated, block: B:14:0x0039  */
    /* JADX WARN: Code duplicated, block: B:152:0x038a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    /* JADX WARN: Code duplicated, block: B:89:0x020f  */
    /* JADX WARN: Code duplicated, block: B:93:0x021b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0221  */
    /* JADX WARN: Instruction removed from duplicated block: B:14:0x0039, please report this as an issue */
    public final Object invokeSuspend(Object obj) throws Exception {
        boolean zIsEmpty;
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        List listSingletonList;
        QZ5 qz5;
        String strBdh;
        InterfaceC6932NaN interfaceC6932NaNDcr;
        String str2;
        String str3;
        Object value;
        C5339Mmj c5339Mmj;
        File file;
        Uri uriFromFile;
        CanvasCreationViewModel canvasCreationViewModel;
        Yoq yoq;
        String str4;
        C4778MbV c4778MbV;
        Object value2;
        C4836McS c4836McS;
        boolean z5;
        Object objA02 = obj;
        switch (this.$t) {
            case 0:
                1HI r4 = 1HI.A02;
                int i = this.A00;
                if (i != 0) {
                    if (i == 1) {
                        04M.A01(objA02);
                    } else {
                        if (i != 2) {
                            throw 18k.A0i();
                        }
                        canvasCreationViewModel = (CanvasCreationViewModel) this.A02;
                        04M.A01(objA02);
                    }
                    canvasCreationViewModel.A0H = (5Jf) objA02;
                    yoq = ((CanvasCreationViewModel) this.A04).A0K;
                    str4 = this.A07;
                    c4778MbV = (C4778MbV) this.A03;
                    do {
                        value2 = yoq.getValue();
                        c4836McS = (C4836McS) value2;
                        if (!c4836McS.A08) {
                            z5 = str4.length() == 0;
                        }
                    } while (!yoq.AYl(value2, C4836McS.A00(null, c4778MbV, c4836McS.A02, str4, c4836McS.A04, c4836McS.A05, c4836McS.A06, c4836McS.A08, z5, false, c4836McS.A0B, false)));
                } else {
                    04M.A01(objA02);
                    Application application = ((CanvasCreationViewModel) this.A04).A00;
                    String str5 = this.A05;
                    long jA07 = 1KD.A01.A07();
                    this.A00 = 1;
                    objA02 = AbstractC5322MmR.A05(application, str5, this, jA07);
                    if (objA02 == r4) {
                        return r4;
                    }
                }
                Bitmap bitmap = (Bitmap) objA02;
                if (bitmap != null) {
                    canvasCreationViewModel = (CanvasCreationViewModel) this.A04;
                    canvasCreationViewModel.A0H.AUe((CancellationException) null);
                    ImagineCanvasDataRepository imagineCanvasDataRepository = canvasCreationViewModel.A04;
                    String str6 = this.A06;
                    NTZ ntz = canvasCreationViewModel.A02;
                    this.A01 = null;
                    this.A02 = canvasCreationViewModel;
                    this.A00 = 2;
                    objA02 = imagineCanvasDataRepository.A03(bitmap, ntz, str6, this);
                    if (objA02 == r4) {
                        return r4;
                    }
                    canvasCreationViewModel.A0H = (5Jf) objA02;
                    yoq = ((CanvasCreationViewModel) this.A04).A0K;
                    str4 = this.A07;
                    c4778MbV = (C4778MbV) this.A03;
                    do {
                        value2 = yoq.getValue();
                        c4836McS = (C4836McS) value2;
                        if (!c4836McS.A08) {
                            if (str4.length() == 0) {
                            }
                        }
                    } while (!yoq.AYl(value2, C4836McS.A00(null, c4778MbV, c4836McS.A02, str4, c4836McS.A04, c4836McS.A05, c4836McS.A06, c4836McS.A08, z5, false, c4836McS.A0B, false)));
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                04P r10 = null;
                072 r9 = null;
                1HI r5 = 1HI.A02;
                String str7 = "";
                if (this.A00 != 0) {
                    str = (String) this.A01;
                    04M.A01(objA02);
                } else {
                    04M.A01(objA02);
                    ImagineVideoViewModel imagineVideoViewModel = (ImagineVideoViewModel) this.A04;
                    C4852Mcj c4852Mcj = imagineVideoViewModel.A0F;
                    synchronized (c4852Mcj) {
                        zIsEmpty = c4852Mcj.A01.isEmpty();
                    }
                    if (!zIsEmpty) {
                        c4852Mcj.A00();
                    }
                    str = "generate_video_for_existing_project";
                    if (imagineVideoViewModel.A0T) {
                        String str8 = this.A07;
                        if (str8 != null) {
                            ImagineVideoRepository imagineVideoRepository = imagineVideoViewModel.A0E;
                            ImagineVideoParams imagineVideoParams = imagineVideoViewModel.A0G;
                            String str9 = imagineVideoParams.A09;
                            String str10 = this.A06;
                            ImagineVideoPromptPiece imagineVideoPromptPiece = (ImagineVideoPromptPiece) this.A03;
                            String str11 = imagineVideoPromptPiece != null ? imagineVideoPromptPiece.A02 : null;
                            String str12 = this.A05;
                            String str13 = imagineVideoParams.A0E;
                            if (imagineVideoPromptPiece != null) {
                                z = csz.areEqual(imagineVideoPromptPiece.A02, imagineVideoParams.A0C);
                            }
                            if (str10 != null) {
                                z2 = str10.equals(imagineVideoParams.A0B);
                            }
                            if (!z) {
                                z3 = z2;
                            }
                            String str14 = z3 ? str13 : null;
                            GenAIWearableMediaInfo genAIWearableMediaInfo = imagineVideoParams.A00;
                            if (genAIWearableMediaInfo != null) {
                                String str15 = genAIWearableMediaInfo.A02;
                                String str16 = genAIWearableMediaInfo.A03;
                                String str17 = genAIWearableMediaInfo.A00;
                                String str18 = genAIWearableMediaInfo.A01;
                                csz.A0n(str15);
                                csz.A0q(str16, 1);
                                r10 = GraphQlCallInput.A02;
                                String strA00 = Nc0.A00(654);
                                r9 = r10.A02();
                                072.A00(r9, str15, strA00);
                                072.A00(r9, str16, "wearable_media_source_type");
                                072.A00(r9, str17, "source_device_serial_number");
                                072.A00(r9, str18, "source_device_type");
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            str = "generate_video_for_new_project";
                            this.A01 = "generate_video_for_new_project";
                            this.A02 = null;
                            this.A00 = 2;
                            NGJ ngj = new NGJ(imagineVideoRepository, this, 4);
                            Object objA01 = ngj.A03;
                            int i2 = ngj.A00;
                            if (i2 == 0) {
                                04M.A01(objA01);
                                try {
                                    if (str10 != null && !QJX.A19(str10)) {
                                        if (str11 == null) {
                                            listSingletonList = null;
                                        }
                                        qz5 = new QZ5(91);
                                        qz5.A0C("is_audio_passthrough", true);
                                        if (str10 == null) {
                                            str10 = "";
                                        }
                                        qz5.A0K(str10, "prompt");
                                        qz5.A0G("prompt_piece_ent_ids", listSingletonList);
                                        qz5.A0F("src_media_upload_id", str8);
                                        qz5.A0F("client_mutation_id", str12);
                                        qz5.A0F("source_remix_post_id", str14);
                                        if (z4) {
                                            072 r0 = qz5.A06();
                                            if (r9 == null) {
                                                r9 = r10.A02();
                                            }
                                            r0.A0H(r9, "wearable_media_info");
                                        }
                                        QZ5 qz6 = new QZ5("New Movie", "FOA_INTENTS", (String) null, (String) null, (String) null, Collections.singletonList(qz5), (List) null, (DefaultConstructorMarker) null, 120, 89);
                                        qz6.A0F("external_conversation_id", str9);
                                        Object objA13 = AbstractC1602L6v.A13(JvO.class);
                                        csz.A0t(objA13, "null cannot be cast to non-null type com.meta.metaai.imagine.video.data.graphql.GenAIImagineVideoProjectMutation.BuilderForInput");
                                        KHk kHk = (KHk) objA13;
                                        kHk.A01.A01(qz6, "input");
                                        5tF r11 = imagineVideoRepository.A02;
                                        1dx r8 = KHk.A00(kHk);
                                        r8.setNetworkTimeoutSeconds(Math.max(30, 2000));
                                        ngj.A01 = null;
                                        ngj.A02 = null;
                                        ngj.A05 = null;
                                        ngj.A06 = null;
                                        ngj.A07 = null;
                                        ngj.A04 = null;
                                        ngj.A08 = true;
                                        ngj.A00 = 1;
                                        objA01 = 8Fl.A01(r11, r8, ngj);
                                        if (objA01 == r5) {
                                            return r5;
                                        }
                                    } else if (str11 == null || QJX.A19(str11)) {
                                        throw 001.A0O("Either prompt or promptPieceIds must be provided");
                                    }
                                    Object objA14 = AbstractC1602L6v.A13(JvO.class);
                                    csz.A0t(objA14, "null cannot be cast to non-null type com.meta.metaai.imagine.video.data.graphql.GenAIImagineVideoProjectMutation.BuilderForInput");
                                    KHk kHk2 = (KHk) objA14;
                                    kHk2.A01.A01(qz6, "input");
                                    5tF r12 = imagineVideoRepository.A02;
                                    1dx r13 = KHk.A00(kHk2);
                                    r13.setNetworkTimeoutSeconds(Math.max(30, 2000));
                                    ngj.A01 = null;
                                    ngj.A02 = null;
                                    ngj.A05 = null;
                                    ngj.A06 = null;
                                    ngj.A07 = null;
                                    ngj.A04 = null;
                                    ngj.A08 = true;
                                    ngj.A00 = 1;
                                    objA01 = 8Fl.A01(r12, r13, ngj);
                                    if (objA01 == r5) {
                                        return r5;
                                    }
                                } catch (Exception e) {
                                    if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                                        throw 001.A0Y(e);
                                    }
                                    throw e;
                                }
                                listSingletonList = Collections.singletonList(str11);
                                qz5 = new QZ5(91);
                                qz5.A0C("is_audio_passthrough", true);
                                if (str10 == null) {
                                    str10 = "";
                                }
                                qz5.A0K(str10, "prompt");
                                qz5.A0G("prompt_piece_ent_ids", listSingletonList);
                                qz5.A0F("src_media_upload_id", str8);
                                qz5.A0F("client_mutation_id", str12);
                                qz5.A0F("source_remix_post_id", str14);
                                if (z4) {
                                    072 r1 = qz5.A06();
                                    if (r9 == null) {
                                        r9 = r10.A02();
                                    }
                                    r1.A0H(r9, "wearable_media_info");
                                }
                                QZ5 qz7 = new QZ5("New Movie", "FOA_INTENTS", (String) null, (String) null, (String) null, Collections.singletonList(qz5), (List) null, (DefaultConstructorMarker) null, 120, 89);
                                qz7.A0F("external_conversation_id", str9);
                            } else {
                                if (i2 != 1) {
                                    throw 18k.A0i();
                                }
                                04M.A01(objA01);
                            }
                            afs afsVar = (afs) objA01;
                            if (afsVar instanceof 8Jm) {
                                NXM nxm = (NXM) HqD.A0n(afsVar);
                                if (nxm != null && (interfaceC6932NaNDcr = nxm.Dcr()) != null) {
                                    ImagineVideoGeneration imagineVideoGenerationA01 = AbstractC5191Mib.A01(interfaceC6932NaNDcr);
                                    if (!interfaceC6932NaNDcr.DBa() || imagineVideoGenerationA01 == null) {
                                        strBdh = interfaceC6932NaNDcr.Bdh();
                                        if (strBdh == null || QJX.A19(strBdh)) {
                                        }
                                        objA02 = M4F.A00(strBdh);
                                    } else {
                                        objA02 = AbstractC1600L6t.A0e(imagineVideoGenerationA01);
                                    }
                                }
                            } else {
                                if (!(afsVar instanceof M4F)) {
                                    throw 18k.A1A();
                                }
                                0sS.A0H("ImagineVideoRepository", "Failed to create video project and start video generation", (Throwable) ((M4F) afsVar).A00);
                            }
                            strBdh = null;
                            objA02 = M4F.A00(strBdh);
                        }
                    } else {
                        ImagineVideoRepository imagineVideoRepository2 = imagineVideoViewModel.A0E;
                        ImagineVideoParams imagineVideoParams2 = imagineVideoViewModel.A0G;
                        String str19 = imagineVideoParams2.A09;
                        String str20 = imagineVideoParams2.A07;
                        if (str20 == null) {
                            str20 = "";
                        }
                        String str21 = imagineVideoParams2.A0D;
                        if (str21 == null) {
                            str21 = "";
                        }
                        String str22 = this.A06;
                        ImagineVideoPromptPiece imagineVideoPromptPiece2 = (ImagineVideoPromptPiece) this.A03;
                        String str23 = imagineVideoPromptPiece2 != null ? imagineVideoPromptPiece2.A02 : null;
                        String str24 = imagineVideoParams2.A0I;
                        String str25 = this.A05;
                        this.A01 = "generate_video_for_existing_project";
                        this.A02 = null;
                        this.A00 = 3;
                        objA02 = imagineVideoRepository2.A02(str19, str20, str21, str22, str23, str24, str25, this, true);
                    }
                    if (objA02 == r5) {
                        return r5;
                    }
                }
                8Jm r14 = (afs) objA02;
                if (r14 instanceof M4F) {
                    ImagineVideoViewModel imagineVideoViewModel2 = (ImagineVideoViewModel) this.A04;
                    imagineVideoViewModel2.A0I(imagineVideoViewModel2.A0H.A01(new cFL(this.A03, imagineVideoViewModel2, this.A06, this.A05, this.A07, 2)));
                    Yoq yoq2 = imagineVideoViewModel2.A0P;
                    do {
                        value = yoq2.getValue();
                        c5339Mmj = (C5339Mmj) value;
                        file = imagineVideoViewModel2.A02;
                    } while (!yoq2.AYl(value, C5339Mmj.A00(null, null, null, c5339Mmj, null, null, null, null, null, null, null, null, null, (file == null || (uriFromFile = Uri.fromFile(file)) == null) ? null : uriFromFile.toString(), null, null, null, null, null, 0.0f, 0.0f, 0, -65539, 8191, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                } else {
                    if (!(r14 instanceof 8Jm)) {
                        throw 18k.A1A();
                    }
                    ImagineVideoGeneration imagineVideoGeneration = (ImagineVideoGeneration) r14.A00;
                    String str26 = imagineVideoGeneration.A04;
                    ImagineVideoViewModel imagineVideoViewModel3 = (ImagineVideoViewModel) this.A04;
                    NTH nth = imagineVideoViewModel3.A0D;
                    ImagineVideoParams imagineVideoParams3 = imagineVideoViewModel3.A0G;
                    String str27 = imagineVideoParams3.A09;
                    String strA01 = MTU.A00(imagineVideoParams3);
                    String str28 = imagineVideoParams3.A0C;
                    EnumC4135MDe enumC4135MDe = EnumC4135MDe.SceneId;
                    String str29 = imagineVideoGeneration.A08;
                    String str30 = str29;
                    if (str29 == null) {
                        str29 = "";
                    }
                    02y r24 = 02y.A00(enumC4135MDe, str29);
                    EnumC4135MDe enumC4135MDe2 = EnumC4135MDe.Prompt;
                    String str31 = this.A06;
                    String str32 = str31;
                    if (str31 == null) {
                        str31 = "";
                    }
                    02y r25 = 02y.A00(enumC4135MDe2, str31);
                    EnumC4135MDe enumC4135MDe3 = EnumC4135MDe.PromptPieceId;
                    ImagineVideoPromptPiece imagineVideoPromptPiece3 = (ImagineVideoPromptPiece) this.A03;
                    if (imagineVideoPromptPiece3 == null || (str2 = imagineVideoPromptPiece3.A02) == null) {
                        str2 = "";
                    }
                    02y r26 = 02y.A00(enumC4135MDe3, str2);
                    EnumC4135MDe enumC4135MDe4 = EnumC4135MDe.ClientButtonClickId;
                    String str33 = this.A05;
                    02y r27 = 02y.A00(enumC4135MDe4, str33);
                    EnumC4135MDe enumC4135MDe5 = EnumC4135MDe.GeneratedVideoId;
                    String str34 = imagineVideoGeneration.A06;
                    02y r28 = 02y.A00(enumC4135MDe5, str34);
                    EnumC4135MDe enumC4135MDe6 = EnumC4135MDe.UserPrompt;
                    String str35 = imagineVideoGeneration.A09;
                    nth.EEK(str, str26, str27, strA01, str28, ImagineVideoViewModel.A02(imagineVideoViewModel3, 4NS.A0M(new 02y[]{r24, r25, r26, r27, r28, 02y.A00(enumC4135MDe6, str35)})), true);
                    imagineVideoViewModel3.A01 = imagineVideoGeneration;
                    ImagineVideoViewModel.A0D(imagineVideoViewModel3, str34);
                    if (str30 == null) {
                        str30 = "";
                    }
                    02y r6 = 02y.A00(enumC4135MDe, str30);
                    if (str32 == null) {
                        str32 = "";
                    }
                    02y r7 = 02y.A00(enumC4135MDe2, str32);
                    if (imagineVideoPromptPiece3 != null && (str3 = imagineVideoPromptPiece3.A02) != null) {
                        str7 = str3;
                    }
                    nth.ECx(strA01, str28, str27, ImagineVideoViewModel.A02(imagineVideoViewModel3, 4NS.A0M(new 02y[]{r6, r7, 02y.A00(enumC4135MDe3, str7), 02y.A00(enumC4135MDe4, str33), 02y.A00(enumC4135MDe5, str34), 02y.A00(enumC4135MDe6, str35)})), false);
                }
                break;
            default:
                return null;
        }
        return Unit.INSTANCE;
    }
}
