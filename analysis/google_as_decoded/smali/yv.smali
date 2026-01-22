.class public final synthetic Lyv;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lyz;


# direct methods
.method public synthetic constructor <init>(Lyz;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lyv;->a:Lyz;

    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget-object p0, p0, Lyv;->a:Lyz;

    .line 2
    .line 3
    iget-object p0, p0, Lyz;->i:Lpac;

    .line 4
    .line 5
    iget-object v0, p0, Lpac;->a:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    check-cast v0, Lyz;

    .line 12
    .line 13
    iput-wide v1, v0, Lyz;->d:J

    .line 14
    .line 15
    iget-object v0, p0, Lpac;->a:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, Lyz;

    .line 18
    .line 19
    iget-wide v1, v0, Lyz;->d:J

    .line 20
    .line 21
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 22
    .line 23
    .line 24
    move-result-wide v3

    .line 25
    const/4 v5, 0x0

    .line 26
    move v6, v5

    .line 27
    :goto_0
    iget-object v7, v0, Lyz;->b:Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 30
    .line 31
    .line 32
    move-result v7

    .line 33
    if-ge v6, v7, :cond_3

    .line 34
    .line 35
    iget-object v7, v0, Lyz;->b:Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    check-cast v7, Lzi;

    .line 42
    .line 43
    if-nez v7, :cond_0

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_0
    iget-object v8, v0, Lyz;->a:Lqa;

    .line 47
    .line 48
    invoke-virtual {v8, v7}, Lqa;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v8

    .line 52
    check-cast v8, Ljava/lang/Long;

    .line 53
    .line 54
    if-nez v8, :cond_1

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_1
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 58
    .line 59
    .line 60
    move-result-wide v8

    .line 61
    cmp-long v8, v8, v3

    .line 62
    .line 63
    if-gez v8, :cond_2

    .line 64
    .line 65
    iget-object v8, v0, Lyz;->a:Lqa;

    .line 66
    .line 67
    invoke-virtual {v8, v7}, Lqa;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    :goto_1
    invoke-virtual {v7, v1, v2}, Lzi;->b(J)V

    .line 71
    .line 72
    .line 73
    :cond_2
    :goto_2
    add-int/lit8 v6, v6, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_3
    iget-boolean v1, v0, Lyz;->e:Z

    .line 77
    .line 78
    if-eqz v1, :cond_7

    .line 79
    .line 80
    iget-object v1, v0, Lyz;->b:Ljava/util/ArrayList;

    .line 81
    .line 82
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    :cond_4
    :goto_3
    add-int/lit8 v1, v1, -0x1

    .line 87
    .line 88
    if-ltz v1, :cond_5

    .line 89
    .line 90
    iget-object v2, v0, Lyz;->b:Ljava/util/ArrayList;

    .line 91
    .line 92
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    if-nez v2, :cond_4

    .line 97
    .line 98
    iget-object v2, v0, Lyz;->b:Ljava/util/ArrayList;

    .line 99
    .line 100
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_5
    iget-object v1, v0, Lyz;->b:Ljava/util/ArrayList;

    .line 105
    .line 106
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    if-nez v1, :cond_6

    .line 111
    .line 112
    iget-object v1, v0, Lyz;->g:Lyx;

    .line 113
    .line 114
    iget-object v2, v1, Lyx;->a:Ljava/lang/Object;

    .line 115
    .line 116
    invoke-static {v2}, Landroid/animation/ValueAnimator;->unregisterDurationScaleChangeListener(Landroid/animation/ValueAnimator$DurationScaleChangeListener;)Z

    .line 117
    .line 118
    .line 119
    const/4 v2, 0x0

    .line 120
    iput-object v2, v1, Lyx;->a:Ljava/lang/Object;

    .line 121
    .line 122
    :cond_6
    iput-boolean v5, v0, Lyz;->e:Z

    .line 123
    .line 124
    :cond_7
    iget-object v0, p0, Lpac;->a:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast v0, Lyz;

    .line 127
    .line 128
    iget-object v0, v0, Lyz;->b:Ljava/util/ArrayList;

    .line 129
    .line 130
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-lez v0, :cond_8

    .line 135
    .line 136
    iget-object p0, p0, Lpac;->a:Ljava/lang/Object;

    .line 137
    .line 138
    check-cast p0, Lyz;

    .line 139
    .line 140
    iget-object v0, p0, Lyz;->h:Labs;

    .line 141
    .line 142
    iget-object p0, p0, Lyz;->c:Ljava/lang/Runnable;

    .line 143
    .line 144
    invoke-virtual {v0, p0}, Labs;->e(Ljava/lang/Runnable;)V

    .line 145
    .line 146
    .line 147
    :cond_8
    return-void
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method
