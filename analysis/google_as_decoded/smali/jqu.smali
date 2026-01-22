.class public final synthetic Ljqu;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:I

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(II)V
    .locals 0

    .line 1
    iput p2, p0, Ljqu;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p1, p0, Ljqu;->a:I

    .line 7
    .line 8
    return-void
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
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, Ljqu;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget p0, p0, Ljqu;->a:I

    .line 6
    .line 7
    check-cast p1, Landroid/speech/ModelDownloadListener;

    .line 8
    .line 9
    add-int/lit8 p0, p0, -0x1

    .line 10
    .line 11
    packed-switch p0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    :pswitch_0
    const/4 p0, 0x5

    .line 15
    goto :goto_0

    .line 16
    :pswitch_1
    const/16 p0, 0xc

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :pswitch_2
    const/16 p0, 0xb

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :pswitch_3
    const/16 p0, 0xa

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :pswitch_4
    const/16 p0, 0x9

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :pswitch_5
    const/16 p0, 0x8

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :pswitch_6
    const/4 p0, 0x7

    .line 32
    goto :goto_0

    .line 33
    :pswitch_7
    const/4 p0, 0x6

    .line 34
    goto :goto_0

    .line 35
    :pswitch_8
    const/4 p0, 0x4

    .line 36
    goto :goto_0

    .line 37
    :pswitch_9
    const/4 p0, 0x3

    .line 38
    goto :goto_0

    .line 39
    :pswitch_a
    const/4 p0, 0x2

    .line 40
    goto :goto_0

    .line 41
    :pswitch_b
    const/4 p0, 0x1

    .line 42
    :goto_0
    invoke-interface {p1, p0}, Landroid/speech/ModelDownloadListener;->onError(I)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    check-cast p1, Landroid/speech/ModelDownloadListener;

    .line 47
    .line 48
    iget p0, p0, Ljqu;->a:I

    .line 49
    .line 50
    invoke-interface {p1, p0}, Landroid/speech/ModelDownloadListener;->onProgress(I)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    nop

    .line 55
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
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
.end method

.method public final synthetic andThen(Ljava/util/function/Consumer;)Ljava/util/function/Consumer;
    .locals 1

    .line 1
    iget v0, p0, Ljqu;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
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
