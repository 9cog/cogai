.class final Lejr;
.super Lkyv;
.source "PG"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lkyv;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
    .line 6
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
.end method


# virtual methods
.method protected final bridge synthetic b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Llwb;

    .line 2
    .line 3
    invoke-virtual {p1}, Llwb;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const-string v0, "unknown enum value: "

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :pswitch_0
    sget-object p0, Lmss;->j:Lmss;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :pswitch_1
    sget-object p0, Lmss;->i:Lmss;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :pswitch_2
    sget-object p0, Lmss;->h:Lmss;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :pswitch_3
    sget-object p0, Lmss;->g:Lmss;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :pswitch_4
    sget-object p0, Lmss;->f:Lmss;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :pswitch_5
    sget-object p0, Lmss;->e:Lmss;

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :pswitch_6
    sget-object p0, Lmss;->d:Lmss;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :pswitch_7
    sget-object p0, Lmss;->c:Lmss;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :pswitch_8
    sget-object p0, Lmss;->b:Lmss;

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :pswitch_9
    sget-object p0, Lmss;->a:Lmss;

    .line 54
    .line 55
    :goto_0
    return-object p0

    .line 56
    nop

    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
.end method
