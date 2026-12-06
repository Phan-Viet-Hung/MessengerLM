package X;

import android.text.SpannableString;
import app.hushmessenger.extension.TonePalette;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NOr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6620NOr extends Vuw implements fum {
    public final int $t;
    public final int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6620NOr(Object obj, int i, int i2) {
        super(2);
        this.$t = i2;
        this.A00 = i;
        this.A01 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0057  */
    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    /* JADX WARN: Code duplicated, block: B:33:0x009e  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b2 A[SYNTHETIC] */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws 0S4 {
        Function3 function3;
        Object value;
        C5333Mmd c5333Mmd;
        MDP mdp;
        C6006MzG c6006MzG;
        String str;
        List list;
        Iterator it;
        Object next;
        MQ7 mq7;
        MQ7 mq8;
        switch (this.$t) {
            case 0:
                1xS r4 = (1xS) obj2;
                csz.A0o(r4);
                Function1 function1 = (Function1) this.A01;
                CharSequence charSequence = (CharSequence) r4.A01;
                int i = this.A00;
                csz.A0q(charSequence, 0);
                SpannableString spannableStringA0I = AbstractC1600L6t.A0I(charSequence);
                C5428Mpj c5428Mpj = new C5428Mpj();
                c5428Mpj.A00 = i;
                AbstractC1603L6w.A13(spannableStringA0I, c5428Mpj);
                return function1.invoke(spannableStringA0I);
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            default:
                C4845Mcc c4845Mcc = (C4845Mcc) obj;
                Integer num = (Integer) obj2;
                csz.A0q(c4845Mcc, 0);
                int i2 = this.A00;
                C1747LDa c1747LDa = (C1747LDa) this.A01;
                if (i2 == c1747LDa.A0G.get()) {
                    Yoq yoq = c1747LDa.A0O;
                    do {
                        value = yoq.getValue();
                        c5333Mmd = (C5333Mmd) value;
                        MDP mdp2 = c1747LDa.A0V;
                        mdp = MDP.ALL;
                        C4845Mcc c4845MccA00 = mdp2 == mdp ? c4845Mcc : C4845Mcc.A00(null, c4845Mcc, mdp2, null, 1310719, true);
                        c6006MzG = new C6006MzG();
                        c6006MzG.A00 = c4845MccA00;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        str = c5333Mmd.A0B;
                        if (str != null) {
                            List list2 = c4845Mcc.A0I;
                            if ((list2 instanceof Collection) && list2.isEmpty()) {
                                list = c4845Mcc.A0I;
                                it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next = it.next();
                                    } else {
                                        next = null;
                                    }
                                    mq7 = (MQ7) next;
                                    if (mq7 != null) {
                                        str = mq7.A06;
                                    } else {
                                        mq8 = (MQ7) QJb.A0y(list);
                                        if (mq8 != null) {
                                            str = mq8.A06;
                                        } else {
                                            str = null;
                                        }
                                        if (c5333Mmd.A07 == 0Rv.A00) {
                                            str = null;
                                        }
                                    }
                                } while (!((MQ7) next).A0A);
                                mq7 = (MQ7) next;
                                if (mq7 != null) {
                                    str = mq7.A06;
                                } else {
                                    mq8 = (MQ7) QJb.A0y(list);
                                    if (mq8 != null) {
                                        str = mq8.A06;
                                    } else {
                                        str = null;
                                    }
                                    if (c5333Mmd.A07 == 0Rv.A00) {
                                        str = null;
                                    }
                                }
                            } else {
                                Iterator it2 = list2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        list = c4845Mcc.A0I;
                                        it = list.iterator();
                                        do {
                                            if (it.hasNext()) {
                                                next = it.next();
                                            } else {
                                                next = null;
                                            }
                                            mq7 = (MQ7) next;
                                            if (mq7 != null) {
                                                str = mq7.A06;
                                            } else {
                                                mq8 = (MQ7) QJb.A0y(list);
                                                if (mq8 != null) {
                                                    str = mq8.A06;
                                                } else {
                                                    str = null;
                                                }
                                                if (c5333Mmd.A07 == 0Rv.A00) {
                                                    str = null;
                                                }
                                            }
                                        } while (!((MQ7) next).A0A);
                                        mq7 = (MQ7) next;
                                        if (mq7 != null) {
                                            str = mq7.A06;
                                        } else {
                                            mq8 = (MQ7) QJb.A0y(list);
                                            if (mq8 != null) {
                                                str = mq8.A06;
                                            } else {
                                                str = null;
                                            }
                                            if (c5333Mmd.A07 == 0Rv.A00) {
                                                str = null;
                                            }
                                        }
                                    } else if (str.equals(((MQ7) it2.next()).A06)) {
                                    }
                                }
                            }
                        } else {
                            list = c4845Mcc.A0I;
                            it = list.iterator();
                            do {
                                if (it.hasNext()) {
                                    next = it.next();
                                } else {
                                    next = null;
                                }
                                mq7 = (MQ7) next;
                                if (mq7 != null) {
                                    str = mq7.A06;
                                } else {
                                    mq8 = (MQ7) QJb.A0y(list);
                                    if (mq8 != null) {
                                        str = mq8.A06;
                                    } else {
                                        str = null;
                                    }
                                    if (c5333Mmd.A07 == 0Rv.A00) {
                                        str = null;
                                    }
                                }
                            } while (!((MQ7) next).A0A);
                            mq7 = (MQ7) next;
                            if (mq7 != null) {
                                str = mq7.A06;
                            } else {
                                mq8 = (MQ7) QJb.A0y(list);
                                if (mq8 != null) {
                                    str = mq8.A06;
                                } else {
                                    str = null;
                                }
                                if (c5333Mmd.A07 == 0Rv.A00) {
                                    str = null;
                                }
                            }
                        }
                    } while (!yoq.AYl(value, C5333Mmd.A01(c5333Mmd, c6006MzG, null, null, null, null, num, str, null, null, null, 0, 0, 8154)));
                    C1747LDa.A0I(c1747LDa, null, i2);
                    if (i2 == c1747LDa.A0G.get() && c1747LDa.A0V != mdp) {
                        C1747LDa.A0B(c1747LDa);
                    }
                }
                return Unit.INSTANCE;
            case 3:
                csz.A0n(obj);
                csz.A0o(obj2);
                function3 = (Function3) this.A01;
                if (function3 != null) {
                }
                return Unit.INSTANCE;
            case 4:
                csz.A0n(obj);
                csz.A0o(obj2);
                function3 = (Function3) this.A01;
                if (function3 != null) {
                }
                return Unit.INSTANCE;
        }
        function3.invoke(obj, obj2, Integer.valueOf(this.A00));
        return Unit.INSTANCE;
    }
}
