.class final Lbkf;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lneh;


# instance fields
.field private final a:I

.field private final b:Lbkc;

.field private final c:Lbjx;


# direct methods
.method public constructor <init>(Lbkc;Lbjx;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbkf;->b:Lbkc;

    .line 5
    .line 6
    iput-object p2, p0, Lbkf;->c:Lbjx;

    .line 7
    .line 8
    iput p3, p0, Lbkf;->a:I

    .line 9
    .line 10
    return-void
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
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lbkf;->a:I

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eq v0, v1, :cond_2

    .line 8
    .line 9
    iget-object p0, p0, Lbkf;->c:Lbjx;

    .line 10
    .line 11
    iget-object p0, p0, Lbjx;->a:Landroid/app/Activity;

    .line 12
    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    :try_start_0
    sget-object p0, Lkyi;->a:Lkyi;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-static {p0}, Lkzi;->h(Ljava/lang/Object;)Lkzi;

    .line 19
    .line 20
    .line 21
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    :goto_0
    invoke-virtual {p0}, Lkzi;->e()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    new-instance v0, Lkve;

    .line 29
    .line 30
    invoke-virtual {p0}, Lkzi;->b()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Lah;

    .line 35
    .line 36
    invoke-direct {v0, p0}, Lkve;-><init>(Lah;)V

    .line 37
    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_1
    throw v2

    .line 41
    :catch_0
    move-exception v0

    .line 42
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    const-string v2, "Expected activity to be a FragmentActivity: "

    .line 53
    .line 54
    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-direct {v1, p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    throw v1

    .line 62
    :cond_2
    iget-object v0, p0, Lbkf;->c:Lbjx;

    .line 63
    .line 64
    iget-object v0, v0, Lbjx;->c:Lneh;

    .line 65
    .line 66
    invoke-interface {v0}, Lneh;->a()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Lkve;

    .line 71
    .line 72
    iget-object p0, p0, Lbkf;->c:Lbjx;

    .line 73
    .line 74
    invoke-virtual {p0}, Lbjx;->a()Lkzi;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    iget-object v1, p0, Lbjx;->c:Lneh;

    .line 79
    .line 80
    invoke-interface {v1}, Lneh;->a()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    check-cast v1, Lkve;

    .line 85
    .line 86
    iget-object v1, p0, Lbjx;->d:Lbkc;

    .line 87
    .line 88
    iget-object v1, v1, Lbkc;->ek:Lneh;

    .line 89
    .line 90
    invoke-interface {v1}, Lneh;->a()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    check-cast v1, Lkjt;

    .line 95
    .line 96
    invoke-virtual {p0}, Lbjx;->a()Lkzi;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    iget-object p0, p0, Lbjx;->c:Lneh;

    .line 101
    .line 102
    invoke-interface {p0}, Lneh;->a()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    check-cast p0, Lkve;

    .line 107
    .line 108
    invoke-virtual {v1}, Lkzi;->e()Z

    .line 109
    .line 110
    .line 111
    move-result p0

    .line 112
    if-eqz p0, :cond_3

    .line 113
    .line 114
    invoke-virtual {v1}, Lkzi;->b()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    instance-of p0, p0, Lni;

    .line 119
    .line 120
    invoke-static {p0}, Lhgz;->am(Z)V

    .line 121
    .line 122
    .line 123
    :cond_3
    new-instance p0, Lpac;

    .line 124
    .line 125
    invoke-direct {p0, v0, v2}, Lpac;-><init>(Ljava/lang/Object;[B)V

    .line 126
    .line 127
    .line 128
    new-instance v0, Lkjt;

    .line 129
    .line 130
    invoke-direct {v0, p0}, Lkjt;-><init>(Lpac;)V

    .line 131
    .line 132
    .line 133
    return-object v0

    .line 134
    :cond_4
    iget-object p0, p0, Lbkf;->b:Lbkc;

    .line 135
    .line 136
    iget-object p0, p0, Lbkc;->ej:Lneh;

    .line 137
    .line 138
    invoke-interface {p0}, Lneh;->a()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    check-cast p0, Lnfx;

    .line 143
    .line 144
    invoke-static {p0}, Ljrp;->b(Lnfx;)Loan;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    return-object p0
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
