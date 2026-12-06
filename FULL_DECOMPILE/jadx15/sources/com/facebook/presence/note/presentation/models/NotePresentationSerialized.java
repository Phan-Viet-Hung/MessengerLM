package com.facebook.presence.note.presentation.models;

import X.001;
import X.002;
import X.0Rv;
import X.0Uz;
import X.0V3;
import X.18k;
import X.18o;
import X.39C;
import X.4HW;
import X.4pr;
import X.8dX;
import X.8dc;
import X.8do;
import X.Dhg;
import X.E4n;
import X.FMQ;
import X.QJa;
import X.QJb;
import X.csz;
import X.ctM;
import X.dLO;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlinx.serialization.Serializable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Serializable
public final class NotePresentationSerialized extends DataClassSuper {
    public static final 0V3[] A06;
    public static final Companion Companion = new Companion();
    public NoteBubbleStyleSerialized A00;
    public E4n A01;
    public String A02;
    public String A03;
    public List A04;
    public List A05;

    public final class Companion {
        public final 4pr serializer() {
            return FMQ.A00;
        }
    }

    static {
        Integer num = 0Rv.A01;
        A06 = new 0V3[]{null, 0Uz.A00(num, new ctM(38)), 0Uz.A00(num, new ctM(39)), null, null, null};
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0087  */
    public final NotePresentation A00() {
        dLO dlo;
        dLO dlo2;
        ArrayList arrayListA0z;
        Integer num;
        ArrayList arrayListA0z2;
        Object next;
        Object next2;
        List list = this.A04;
        NoteUserProfileStyle noteUserProfileStyle = null;
        if (list != null) {
            QJa qJa = this.A05;
            if (qJa == null) {
                qJa = QJa.A00;
            }
            ArrayList arrayListA1D = QJb.A1D(qJa, list);
            Iterator it = arrayListA1D.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((dLO) next).A01 != 8do.A02);
            dlo = (dLO) next;
            Iterator it2 = arrayListA1D.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (((dLO) next2).A01 != 8do.A03);
            dlo2 = (dLO) next2;
        } else {
            dlo = null;
            dlo2 = null;
        }
        NoteBubbleStyleSerialized noteBubbleStyleSerialized = this.A00;
        String str = noteBubbleStyleSerialized.A01;
        Integer numA00 = str != null ? 8dX.A00(str) : null;
        List list2 = noteBubbleStyleSerialized.A02;
        if (list2 != null) {
            arrayListA0z = 001.A0z();
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                Integer numA01 = 8dX.A00(001.A0n(it3));
                if (numA01 != null) {
                    arrayListA0z.add(numA01);
                }
            }
        } else {
            arrayListA0z = QJa.A00;
        }
        Integer num2 = noteBubbleStyleSerialized.A00;
        if (num2 != null) {
            num = 0Rv.A00(4)[num2.intValue()];
            if (num == null) {
                num = 0Rv.A00;
            }
        } else {
            num = 0Rv.A00;
        }
        NoteBubbleStyle noteBubbleStyle = new NoteBubbleStyle(numA00, num, arrayListA0z);
        NotePresentationDecoration notePresentationDecorationA00 = dlo != null ? dlo.A00() : null;
        NotePresentationDecoration notePresentationDecorationA01 = dlo2 != null ? dlo2.A00() : null;
        E4n e4n = this.A01;
        if (e4n != null) {
            List list3 = e4n.A00;
            if (list3 != null) {
                arrayListA0z2 = 001.A0z();
                Iterator it4 = list3.iterator();
                while (it4.hasNext()) {
                    Integer numA02 = 8dX.A00(001.A0n(it4));
                    if (numA02 != null) {
                        arrayListA0z2.add(numA02);
                    }
                }
            } else {
                arrayListA0z2 = QJa.A00;
            }
            noteUserProfileStyle = new NoteUserProfileStyle(arrayListA0z2);
        }
        String str2 = this.A03;
        Enum[] enumArrValues = 8dc.values();
        LinkedHashMap linkedHashMapA0m = Dhg.A0m(39C.A00(enumArrValues.length));
        for (Enum r1 : enumArrValues) {
            linkedHashMapA0m.put(r1.name(), r1);
        }
        return new NotePresentation(noteBubbleStyle, (Enum) linkedHashMapA0m.get(str2), notePresentationDecorationA00, notePresentationDecorationA01, noteUserProfileStyle, this.A02);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NotePresentationSerialized) {
                NotePresentationSerialized notePresentationSerialized = (NotePresentationSerialized) obj;
                if (!csz.areEqual(this.A00, notePresentationSerialized.A00) || !csz.areEqual(this.A04, notePresentationSerialized.A04) || !csz.areEqual(this.A05, notePresentationSerialized.A05) || !csz.areEqual(this.A01, notePresentationSerialized.A01) || !csz.areEqual(this.A03, notePresentationSerialized.A03) || !csz.areEqual(this.A02, notePresentationSerialized.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((18k.A07(this.A00) + 002.A04(this.A04)) * 31) + 002.A04(this.A05)) * 31) + 002.A04(this.A01)) * 31) + 18o.A03(this.A03)) * 31) + 4HW.A07(this.A02);
    }
}
