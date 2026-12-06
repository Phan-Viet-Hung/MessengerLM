package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;
import com.facebook.rtc.interfaces.CallSurfaceLoggingParams;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.feature.forwardmessage.event.ForwardMessageEvent;
import com.facebook.xapp.messaging.reactions.customreactions.data.ReactionsViewModel;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: renamed from: X.NHu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6447NHu extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;
    public final Object A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6447NHu(Context context, Uri uri, MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment, 5Bx r5, boolean z) {
        super(2, r5);
        this.$t = 3;
        this.A04 = msgrQuicksnapComposerFragment;
        this.A01 = uri;
        this.A05 = z;
        this.A03 = context;
    }

    public final 5Bx create(Object obj, 5Bx r11) {
        boolean z;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        int i;
        Object obj6;
        Object obj7;
        Object obj8;
        boolean z2;
        int i2;
        Object obj9;
        Object obj10;
        boolean z3;
        Object obj11;
        int i3;
        switch (this.$t) {
            case 0:
                obj7 = this.A04;
                obj6 = this.A02;
                z2 = this.A05;
                obj8 = this.A03;
                i2 = 0;
                C6447NHu c6447NHu = new C6447NHu(obj8, obj6, obj7, r11, i2, z2);
                c6447NHu.A01 = obj;
                return c6447NHu;
            case TonePalette.NEUTRAL /* 1 */:
                obj4 = this.A01;
                obj5 = this.A03;
                obj2 = this.A02;
                obj3 = this.A04;
                z = this.A05;
                i = 1;
                return new C6447NHu(obj5, obj4, obj3, obj2, r11, i, z);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj9 = this.A04;
                obj10 = this.A02;
                z3 = this.A05;
                obj11 = this.A03;
                i3 = 2;
                return new C6447NHu(obj11, obj10, obj9, r11, i3, z3);
            case 3:
                MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment = (MsgrQuicksnapComposerFragment) this.A04;
                return new C6447NHu((Context) this.A03, (Uri) this.A01, msgrQuicksnapComposerFragment, r11, this.A05);
            case 4:
                obj6 = this.A02;
                obj7 = this.A04;
                obj8 = this.A03;
                z2 = this.A05;
                i2 = 4;
                C6447NHu c6447NHu2 = new C6447NHu(obj8, obj6, obj7, r11, i2, z2);
                c6447NHu2.A01 = obj;
                return c6447NHu2;
            case 5:
                obj6 = this.A02;
                obj7 = this.A04;
                obj8 = this.A03;
                z2 = this.A05;
                i2 = 5;
                C6447NHu c6447NHu3 = new C6447NHu(obj8, obj6, obj7, r11, i2, z2);
                c6447NHu3.A01 = obj;
                return c6447NHu3;
            case 6:
                z = this.A05;
                obj2 = this.A02;
                obj3 = this.A04;
                obj4 = this.A01;
                obj5 = this.A03;
                i = 6;
                return new C6447NHu(obj5, obj4, obj3, obj2, r11, i, z);
            default:
                obj10 = this.A02;
                obj9 = this.A04;
                z3 = this.A05;
                obj11 = this.A03;
                i3 = 7;
                return new C6447NHu(obj11, obj10, obj9, r11, i3, z3);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x01b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c9  */
    public final Object invokeSuspend(Object obj) {
        Object objA00;
        String path;
        0KP r0;
        List listSingletonList;
        Object objA01 = obj;
        switch (this.$t) {
            case 0:
                5zU r2 = (5zU) this.A01;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
                Object obj2 = this.A04;
                Object obj3 = this.A02;
                boolean z = this.A05;
                Q0C q0c = new Q0C(obj2, obj3, (5Bx) null, 4, z);
                1Eu r1 = 1Eu.A00;
                1G9.A06(r1, q0c, r2);
                1G9.A06(r1, new Q0F(this.A02, this.A03, obj2, (5Bx) null, 3, z), r2);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
                ((PKl) this.A01).A04((Context) this.A03, (ImageAttachmentData) null, (Message) ((1G5) this.A02).element, ((ForwardMessageEvent) this.A04).A00, this.A05);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                1HI r8 = 1HI.A02;
                int i = this.A00;
                if (i == 0) {
                    04M.A01(objA01);
                    1BG r3 = new 1BG();
                    UserKey userKey = (UserKey) this.A04;
                    r3.A01(userKey.type, userKey.id);
                    User user = new User(r3);
                    3CK r4 = 1EX.A00();
                    Ndi ndi = new Ndi(user, this.A02, (5Bx) null, 62);
                    this.A01 = null;
                    this.A00 = 1;
                    objA01 = 1G9.A00(this, r4, ndi);
                    if (objA01 == r8) {
                        return r8;
                    }
                } else {
                    if (i != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                }
                ThreadKey threadKey = (ThreadKey) objA01;
                7o0 r5 = (7o0) 1DJ.A06(((PLr) this.A02).A04, 98909);
                boolean z2 = this.A05;
                String str = ((UserKey) this.A04).id;
                csz.A0a(str);
                5QO r10 = new 5QO(threadKey, (CallSurfaceLoggingParams) null, 18l.A0f(), "people_tab_missed_call_context", "people_tab_missed_call_context", "people_tab_missed_call", (String) null, (String) null, Long.parseLong(str), z2, true, false, false);
                PLr pLr = (PLr) this.A02;
                r5.A0F(pLr.A00, pLr.A04, r10);
                ANR.A1M(this.A03, threadKey);
                break;
            case 3:
                1HI r9 = 1HI.A02;
                int i2 = this.A00;
                try {
                    try {
                        if (i2 != 0) {
                            if (i2 == 1) {
                                04M.A01(objA01);
                            } else if (i2 == 2 || i2 != 3) {
                                04M.A01(objA01);
                            } else {
                                04M.A01(objA01);
                            }
                            path = ((Uri) this.A01).getPath();
                            if (path != null) {
                                Context context = (Context) this.A03;
                                csz.A0p(context);
                                r0 = Rl2.A01(context, path);
                                if (r0 != null) {
                                    r0.delete();
                                }
                            }
                        } else {
                            04M.A01(objA01);
                            RrC rrCA1p = ((MsgrQuicksnapComposerFragment) this.A04).A1p();
                            Uri uri = (Uri) this.A01;
                            this.A00 = 1;
                            objA01 = 1G9.A00(this, 1EX.A00(), new SU9(uri, rrCA1p, (5Bx) null, 14));
                            if (objA01 == r9) {
                                return r9;
                            }
                        }
                        Bitmap bitmap = (Bitmap) objA01;
                        if (bitmap != null) {
                            3CK r6 = 1EX.A01();
                            SU9 su9 = new SU9(bitmap, (MsgrQuicksnapComposerFragment) this.A04, (5Bx) null, 19);
                            this.A02 = null;
                            this.A00 = 2;
                            objA00 = 1G9.A00(this, r6, su9);
                        } else if (!this.A05) {
                            path = ((Uri) this.A01).getPath();
                            if (path != null) {
                                Context context2 = (Context) this.A03;
                                csz.A0p(context2);
                                r0 = Rl2.A01(context2, path);
                                if (r0 != null) {
                                    r0.delete();
                                }
                            }
                        } else {
                            3CK r7 = 1EX.A01();
                            SUF suf = new SUF((MsgrQuicksnapComposerFragment) this.A04, (5Bx) null, 26);
                            this.A02 = null;
                            this.A00 = 3;
                            objA00 = 1G9.A00(this, r7, suf);
                        }
                    } catch (Exception e) {
                        0sS.A0N(QJC.A00(304), e, "Failed to animate video quicksnap");
                        if (this.A05) {
                            3CK r11 = 1EX.A01();
                            SUF suf2 = new SUF((MsgrQuicksnapComposerFragment) this.A04, (5Bx) null, 27);
                            this.A02 = null;
                            this.A00 = 4;
                            objA00 = 1G9.A00(this, r11, suf2);
                            if (objA00 == r9) {
                                return r9;
                            }
                        }
                    }
                    if (objA00 == r9) {
                        return r9;
                    }
                    path = ((Uri) this.A01).getPath();
                    if (path != null) {
                        Context context3 = (Context) this.A03;
                        csz.A0p(context3);
                        r0 = Rl2.A01(context3, path);
                        if (r0 != null) {
                            r0.delete();
                        }
                    }
                } catch (Throwable th) {
                    String path2 = ((Uri) this.A01).getPath();
                    if (path2 != null) {
                        Context context4 = (Context) this.A03;
                        csz.A0p(context4);
                        0KP r12 = Rl2.A01(context4, path2);
                        if (r12 != null) {
                            r12.delete();
                        }
                    }
                    throw th;
                }
                break;
            case 4:
                5zU r13 = (5zU) this.A01;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
                ReactionsViewModel reactionsViewModel = (ReactionsViewModel) this.A02;
                reactionsViewModel.A02 = 1G9.A05(new Hg1(this.A03, this.A04, reactionsViewModel, (5Bx) null, 4, this.A05), r13);
                return Unit.INSTANCE;
            case 5:
                5zU r14 = (5zU) this.A01;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
                ReactionsViewModel reactionsViewModel2 = (ReactionsViewModel) this.A02;
                reactionsViewModel2.A02 = 1G9.A05(new Hg1(this.A03, this.A04, reactionsViewModel2, (5Bx) null, 6, this.A05), r14);
                return Unit.INSTANCE;
            case 6:
                1HI r15 = 1HI.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    04M.A01(objA01);
                    if (this.A05) {
                        GYn gYn = (GYn) this.A02;
                        long j = GYn.A09;
                        long j2 = gYn.A02;
                        this.A00 = 1;
                        if (1yl.A01(this, j2) == r15) {
                            return r15;
                        }
                    }
                } else {
                    if (i3 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                }
                Fv3.A1W(this.A04);
                Number number = (Number) this.A01;
                if (number != null) {
                    ((2Vu) this.A03).A02(ANT.A0U(number.intValue()));
                }
                break;
            default:
                1HI r16 = 1HI.A02;
                int i4 = this.A00;
                if (i4 == 0) {
                    04M.A01(objA01);
                    CanvasCreationViewModel canvasCreationViewModel = (CanvasCreationViewModel) this.A02;
                    ImagineCanvasParams imagineCanvasParams = canvasCreationViewModel.A05;
                    String str2 = imagineCanvasParams.A0O;
                    if (str2 == null || imagineCanvasParams.A02 != 4So.A02) {
                        fum fumVar = canvasCreationViewModel.A0F;
                        C4840McX c4840McX = canvasCreationViewModel.A03;
                        if (c4840McX == null) {
                            throw 001.A0P();
                        }
                        fumVar.invoke(Collections.singletonList(c4840McX), ((CanvasCreationViewModel) this.A02).A0G);
                    } else {
                        canvasCreationViewModel.A0E.invoke(this.A04);
                        CanvasCreationViewModel canvasCreationViewModel2 = (CanvasCreationViewModel) this.A02;
                        ImagineCanvasDataRepository imagineCanvasDataRepository = canvasCreationViewModel2.A04;
                        if (this.A05 || !18k.A1Y(AbstractC1600L6t.A0W(canvasCreationViewModel2.A01), 36318887701264455L)) {
                            C4840McX c4840McX2 = ((CanvasCreationViewModel) this.A02).A03;
                            if (c4840McX2 != null) {
                                listSingletonList = Collections.singletonList(c4840McX2.A04);
                            }
                        } else {
                            listSingletonList = (List) this.A03;
                        }
                        this.A01 = null;
                        this.A00 = 1;
                        if (imagineCanvasDataRepository.A04.A03(str2, listSingletonList, this) == r16) {
                            return r16;
                        }
                    }
                } else {
                    if (i4 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                }
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6447NHu(Object obj, Object obj2, Object obj3, Object obj4, 5Bx r6, int i, boolean z) {
        super(2, r6);
        this.$t = i;
        this.A01 = obj2;
        this.A03 = obj;
        this.A02 = obj4;
        this.A04 = obj3;
        this.A05 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6447NHu(Object obj, Object obj2, Object obj3, 5Bx r5, int i, boolean z) {
        super(2, r5);
        this.$t = i;
        this.A04 = obj3;
        this.A02 = obj2;
        this.A05 = z;
        this.A03 = obj;
    }
}
