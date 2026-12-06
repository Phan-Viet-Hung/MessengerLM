package X;

import android.app.Application;
import android.graphics.Bitmap;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.channels.pause.msys.repo.ChannelPauseRepository;
import com.facebook.messaging.publicchats.join.repo.remote.JoinPublicChatViaThreadIdRemoteDataSource;
import com.google.common.collect.ImmutableListMultimap;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NHh extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final String A05;
    public final String A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHh(C1746LCy c1746LCy, MC4 mc4, String str, String str2, String str3, 5Bx r7) {
        super(2, r7);
        this.$t = 3;
        this.A03 = c1746LCy;
        this.A04 = str;
        this.A05 = str2;
        this.A06 = str3;
        this.A02 = mc4;
    }

    public final 5Bx create(Object obj, 5Bx r11) {
        Object obj2;
        String str;
        String str2;
        String str3;
        Object obj3;
        Object obj4;
        int i;
        switch (this.$t) {
            case 0:
                obj2 = this.A03;
                str = this.A06;
                str2 = this.A04;
                str3 = this.A05;
                obj4 = this.A02;
                obj3 = this.A01;
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                obj3 = this.A01;
                str = this.A06;
                str2 = this.A04;
                str3 = this.A05;
                obj2 = this.A03;
                obj4 = this.A02;
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj2 = this.A03;
                str = this.A06;
                str2 = this.A04;
                str3 = this.A05;
                obj3 = this.A01;
                obj4 = this.A02;
                i = 2;
                break;
            default:
                return new NHh((C1746LCy) this.A03, (MC4) this.A02, this.A04, this.A05, this.A06, r11);
        }
        return new NHh(obj3, obj2, obj4, str, str2, str3, r11, i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:16:0x0051 A[LOOP:1: B:15:0x004f->B:16:0x0051, LOOP_END] */
    public final Object invokeSuspend(Object obj) throws Exception {
        C1746LCy c1746LCy;
        C5178MiL c5178MiL;
        String str;
        int i;
        Yoq yoq;
        Object value;
        QJa qJa;
        ArrayList arrayListA10;
        int i2;
        Object objA05 = obj;
        switch (this.$t) {
            case 0:
                1HI r6 = 1HI.A02;
                int i3 = this.A00;
                try {
                    if (i3 == 0) {
                        04M.A01(objA05);
                        ChannelPauseRepository channelPauseRepository = (ChannelPauseRepository) this.A03;
                        String str2 = this.A06;
                        String str3 = this.A04;
                        String str4 = this.A05;
                        this.A00 = 1;
                        if (ChannelPauseRepository.A00(channelPauseRepository, str2, str3, str4, this) == r6) {
                            return r6;
                        }
                    } else {
                        if (i3 != 1) {
                            throw 18k.A0i();
                        }
                        04M.A01(objA05);
                    }
                    4HW.A1R(this.A01);
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    0sS.A0H("ChannelPauseRepository", "pauseChannel: failed", e2);
                    ANR.A1M(this.A02, e2);
                    return Unit.INSTANCE;
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA05);
                C0606Klx c0606Klx = new C0606Klx(this.A02, 4HW.A1B(false), 21);
                try {
                    Q8U q8u = (Q8U) 1DJ.A06((FbUserSession) this.A01, 82044);
                    FbUserSession fbUserSession = (FbUserSession) this.A01;
                    String str5 = this.A06;
                    ImmutableListMultimap immutableListMultimapA03 = ImmutableListMultimap.A03(this.A04, 7Br.A0w(0L));
                    csz.A0a(immutableListMultimapA03);
                    q8u.FPj(fbUserSession, (Odf) this.A03, immutableListMultimapA03, str5, new HqS(c0606Klx, 3), new Km1(c0606Klx, 85));
                } catch (CancellationException e3) {
                    c0606Klx.invoke(false);
                    throw e3;
                } catch (Exception e4) {
                    0sS.A0H("CloseFriendsFeedReactionSender", "Failed to send story reaction", e4);
                    c0606Klx.invoke(false);
                }
                break;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                1HI r7 = 1HI.A02;
                int i4 = this.A00;
                try {
                    if (i4 == 0) {
                        04M.A01(objA05);
                        JoinPublicChatViaThreadIdRemoteDataSource joinPublicChatViaThreadIdRemoteDataSource = (JoinPublicChatViaThreadIdRemoteDataSource) 19I.A0F(((JTp) this.A03).A01);
                        String str6 = this.A06;
                        String str7 = this.A04;
                        String str8 = this.A05;
                        this.A00 = 1;
                        if (joinPublicChatViaThreadIdRemoteDataSource.A00(str6, str7, str8, this) == r7) {
                            return r7;
                        }
                    } else {
                        if (i4 != 1) {
                            throw 18k.A0i();
                        }
                        04M.A01(objA05);
                    }
                    4HW.A1R(this.A01);
                } catch (Exception e5) {
                    0sS.A0H("JoinPublicChatViaThreadIdRepository", "joinPublicChatViaThreadID: failed", e5);
                    ANR.A1M(this.A02, e5);
                }
                break;
            default:
                1HI r8 = 1HI.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        04M.A01(objA05);
                    } else {
                        04M.A01(objA05);
                    }
                    c1746LCy = (C1746LCy) this.A03;
                    c5178MiL = c1746LCy.A05;
                    if (objA05 == null) {
                        C5178MiL.A01(c5178MiL, "image_upload_failed");
                    } else {
                        C5178MiL.A01(c5178MiL, "image_upload_success");
                        str = this.A05;
                        String str9 = this.A06;
                        Object obj2 = this.A02;
                        C1746LCy.A01(c1746LCy);
                        ImagineGenerationImageRepository imagineGenerationImageRepository = c1746LCy.A08;
                        i = c1746LCy.A00;
                        csz.A0q(str, 1);
                        csz.A0i(obj2);
                        yoq = imagineGenerationImageRepository.A0A;
                        do {
                            value = yoq.getValue();
                            qJa = QJa.A00;
                            arrayListA10 = 001.A10(i);
                            for (i2 = 0; i2 < i; i2++) {
                                arrayListA10.add(new C5127MhR(null, null, 0Rv.A00, str));
                            }
                        } while (!yoq.AYl(value, new C4792Mbj(str, QJb.A1D(arrayListA10, qJa), i, false)));
                        ImagineNetworkService imagineNetworkService = imagineGenerationImageRepository.A08;
                        ImageAspectRatio imageAspectRatio = imagineGenerationImageRepository.A07;
                        String strA0f = 18l.A0f();
                        04P r10 = GraphQlCallInput.A02;
                        072 r13 = r10.A02();
                        072.A00(r13, objA05, "image_handle");
                        072.A00(r13, str, "prompt");
                        072.A00(r13, (Object) null, "client_request_index");
                        072.A00(r13, (Object) null, "intent");
                        072.A00(r13, (Object) null, "is_initial_request");
                        072.A00(r13, (Object) null, "num_images");
                        072.A00(r13, (Object) null, "orientation");
                        072.A00(r13, (Object) null, "prompt_id");
                        AbstractC1600L6t.A1R(r13, "num_images", i);
                        072.A00(r13, AbstractC5342Mmm.A07(imageAspectRatio), "orientation");
                        072.A00(r13, str9, "prompt_id");
                        072.A00(r13, obj2.toString(), "intent");
                        1bk r12 = AbstractC1601L6u.A0M();
                        String strA0m = AbstractC1603L6w.A0m(r12, imagineNetworkService);
                        String strA01 = AbstractC5295Mlp.A01(imagineNetworkService.A03);
                        csz.A0q(strA01, 0);
                        072 r11 = 7Br.A0K(r10, strA01, strA0m);
                        072.A00(r11, imagineNetworkService.A05, "surface_string_override");
                        C5686Mtu c5686MtuA00 = MTJ.A00();
                        GraphQlQueryParamSet graphQlQueryParamSet = c5686MtuA00.A01;
                        1bk r0 = graphQlQueryParamSet.A00;
                        AbstractC1601L6u.A1P(r13, r0, "params");
                        AbstractC1601L6u.A1P(r11, r0, strA0m);
                        graphQlQueryParamSet.A01(r12, "entrypoint_params");
                        graphQlQueryParamSet.A06("gen_ai_prompt_submission_event_id", strA0f);
                        1dx r1 = C5686Mtu.A00(c5686MtuA00);
                        r1.setNetworkTimeoutSeconds(imagineNetworkService.A00);
                        c1746LCy.A0R = 1wa.A03(imagineGenerationImageRepository.A09, new 6Ca(new NHc(imagineGenerationImageRepository, str, null, i), new C6355NCe(imageAspectRatio, str, strA0f, MU1.A00(imagineNetworkService.A04.A00, r1), 4), 4));
                    }
                } else {
                    04M.A01(objA05);
                    Application application = ((C1746LCy) this.A03).A01;
                    String str10 = this.A04;
                    long jA07 = 1KD.A01.A07();
                    this.A00 = 1;
                    objA05 = AbstractC5322MmR.A05(application, str10, this, jA07);
                    if (objA05 == r8) {
                        return r8;
                    }
                }
                Bitmap bitmap = (Bitmap) objA05;
                if (bitmap != null) {
                    ImagineGenerationImageRepository imagineGenerationImageRepository2 = ((C1746LCy) this.A03).A08;
                    this.A01 = null;
                    this.A00 = 2;
                    objA05 = imagineGenerationImageRepository2.A08.A07(bitmap, this);
                    if (objA05 == r8) {
                        return r8;
                    }
                    c1746LCy = (C1746LCy) this.A03;
                    c5178MiL = c1746LCy.A05;
                    if (objA05 == null) {
                        C5178MiL.A01(c5178MiL, "image_upload_failed");
                    } else {
                        C5178MiL.A01(c5178MiL, "image_upload_success");
                        str = this.A05;
                        String str11 = this.A06;
                        Object obj3 = this.A02;
                        C1746LCy.A01(c1746LCy);
                        ImagineGenerationImageRepository imagineGenerationImageRepository3 = c1746LCy.A08;
                        i = c1746LCy.A00;
                        csz.A0q(str, 1);
                        csz.A0i(obj3);
                        yoq = imagineGenerationImageRepository3.A0A;
                        do {
                            value = yoq.getValue();
                            qJa = QJa.A00;
                            arrayListA10 = 001.A10(i);
                            while (i2 < i) {
                                arrayListA10.add(new C5127MhR(null, null, 0Rv.A00, str));
                            }
                        } while (!yoq.AYl(value, new C4792Mbj(str, QJb.A1D(arrayListA10, qJa), i, false)));
                        ImagineNetworkService imagineNetworkService2 = imagineGenerationImageRepository3.A08;
                        ImageAspectRatio imageAspectRatio2 = imagineGenerationImageRepository3.A07;
                        String strA0f2 = 18l.A0f();
                        04P r14 = GraphQlCallInput.A02;
                        072 r15 = r14.A02();
                        072.A00(r15, objA05, "image_handle");
                        072.A00(r15, str, "prompt");
                        072.A00(r15, (Object) null, "client_request_index");
                        072.A00(r15, (Object) null, "intent");
                        072.A00(r15, (Object) null, "is_initial_request");
                        072.A00(r15, (Object) null, "num_images");
                        072.A00(r15, (Object) null, "orientation");
                        072.A00(r15, (Object) null, "prompt_id");
                        AbstractC1600L6t.A1R(r15, "num_images", i);
                        072.A00(r15, AbstractC5342Mmm.A07(imageAspectRatio2), "orientation");
                        072.A00(r15, str11, "prompt_id");
                        072.A00(r15, obj3.toString(), "intent");
                        1bk r16 = AbstractC1601L6u.A0M();
                        String strA0m2 = AbstractC1603L6w.A0m(r16, imagineNetworkService2);
                        String strA02 = AbstractC5295Mlp.A01(imagineNetworkService2.A03);
                        csz.A0q(strA02, 0);
                        072 r17 = 7Br.A0K(r14, strA02, strA0m2);
                        072.A00(r17, imagineNetworkService2.A05, "surface_string_override");
                        C5686Mtu c5686MtuA01 = MTJ.A00();
                        GraphQlQueryParamSet graphQlQueryParamSet2 = c5686MtuA01.A01;
                        1bk r2 = graphQlQueryParamSet2.A00;
                        AbstractC1601L6u.A1P(r15, r2, "params");
                        AbstractC1601L6u.A1P(r17, r2, strA0m2);
                        graphQlQueryParamSet2.A01(r16, "entrypoint_params");
                        graphQlQueryParamSet2.A06("gen_ai_prompt_submission_event_id", strA0f2);
                        1dx r3 = C5686Mtu.A00(c5686MtuA01);
                        r3.setNetworkTimeoutSeconds(imagineNetworkService2.A00);
                        c1746LCy.A0R = 1wa.A03(imagineGenerationImageRepository3.A09, new 6Ca(new NHc(imagineGenerationImageRepository3, str, null, i), new C6355NCe(imageAspectRatio2, str, strA0f2, MU1.A00(imagineNetworkService2.A04.A00, r3), 4), 4));
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHh(Object obj, Object obj2, Object obj3, String str, String str2, String str3, 5Bx r8, int i) {
        super(2, r8);
        this.$t = i;
        this.A01 = obj;
        this.A06 = str;
        this.A04 = str2;
        this.A05 = str3;
        this.A03 = obj2;
        this.A02 = obj3;
    }
}
