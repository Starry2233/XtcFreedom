package com.xtc.wear.widget.a;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;

public class e {
    private static final int a = 6;
    private static final int b = 3;
    private final int c;
    private final int d;
    private final LinkedList<Integer> e;
    private int f;

    public e() {
        this(6, 3);
    }

    public e(int i, int i2) {
        this.e = new LinkedList<>();
        this.f = 1;
        this.c = i;
        this.d = i2;
    }

    public int a(int i) {
        b(i);
        a(this.e, this.d);
        return this.e.getLast().intValue();
    }

    private void b(int i) {
        int i2 = i >= 0 ? 1 : -1;
        if (i2 != this.f) {
            this.f = i2;
            this.e.clear();
        }
        if (this.e.size() > this.c) {
            this.e.removeFirst();
        }
        this.e.addLast(Integer.valueOf(i));
    }

    private void a(LinkedList<Integer> linkedList, int i) {
        if (linkedList == null || linkedList.isEmpty()) return;
        int size = linkedList.size();
        if (i < 1) i = 1;
        int[] iArr = new int[size];
        Iterator<Integer> it = linkedList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Integer next = it.next();
            int i3 = i2 + 1;
            iArr[i2] = next != null ? next.intValue() : 0;
            i2 = i3;
        }
        int i4 = i / 2;
        int[] iArr3 = new int[(i4 * 2) + 1];
        for (int i5 = 0; i5 < size; i5++) {
            int i6 = i5 - i4;
            int i7 = i5 + i4;
            if (i6 < 0) i6 = 0;
            if (i7 >= size) i7 = size - 1;
            int i8 = (i7 - i6) + 1;
            System.arraycopy(iArr, i6, iArr3, 0, i8);
            Arrays.sort(iArr3, 0, i8);
            if (i8 % 2 == 1) {
                iArr[i5] = iArr3[i8 / 2];
            } else {
                int i9 = i8 / 2;
                iArr[i5] = (int) ((((long) iArr3[i9 - 1]) + ((long) iArr3[i9])) / 2);
            }
        }
    }
}
