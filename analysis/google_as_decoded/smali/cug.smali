.class public final Lcug;
.super Ljava/lang/Exception;
.source "PG"


# instance fields
.field public final a:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/16 p1, 0x23

    iput p1, p0, Lcug;->a:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/Throwable;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput p3, p0, Lcug;->a:I

    return-void
.end method

.method public static a(I)I
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/16 p0, 0x23

    .line 4
    .line 5
    return p0

    .line 6
    :cond_0
    add-int/lit8 p0, p0, -0x1

    .line 7
    .line 8
    if-eqz p0, :cond_6

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    if-eq p0, v0, :cond_5

    .line 12
    .line 13
    const/4 v0, 0x2

    .line 14
    if-eq p0, v0, :cond_4

    .line 15
    .line 16
    const/4 v0, 0x3

    .line 17
    if-eq p0, v0, :cond_3

    .line 18
    .line 19
    const/4 v0, 0x4

    .line 20
    if-eq p0, v0, :cond_2

    .line 21
    .line 22
    const/4 v0, 0x5

    .line 23
    if-eq p0, v0, :cond_1

    .line 24
    .line 25
    const/16 p0, 0x15

    .line 26
    .line 27
    return p0

    .line 28
    :cond_1
    const/16 p0, 0x19

    .line 29
    .line 30
    return p0

    .line 31
    :cond_2
    const/16 p0, 0x18

    .line 32
    .line 33
    return p0

    .line 34
    :cond_3
    const/16 p0, 0x17

    .line 35
    .line 36
    return p0

    .line 37
    :cond_4
    const/16 p0, 0x16

    .line 38
    .line 39
    return p0

    .line 40
    :cond_5
    const/16 p0, 0x14

    .line 41
    .line 42
    return p0

    .line 43
    :cond_6
    const/16 p0, 0x13

    .line 44
    .line 45
    return p0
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
.end method

.method public static b(I)I
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/16 p0, 0x23

    .line 4
    .line 5
    return p0

    .line 6
    :cond_0
    add-int/lit8 p0, p0, -0x1

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    const/16 p0, 0x12

    .line 12
    .line 13
    return p0

    .line 14
    :pswitch_0
    const/16 p0, 0x10

    .line 15
    .line 16
    return p0

    .line 17
    :pswitch_1
    const/16 p0, 0x11

    .line 18
    .line 19
    return p0

    .line 20
    :pswitch_2
    const/16 p0, 0xf

    .line 21
    .line 22
    return p0

    .line 23
    :pswitch_3
    const/16 p0, 0xe

    .line 24
    .line 25
    return p0

    .line 26
    :pswitch_4
    const/16 p0, 0xd

    .line 27
    .line 28
    return p0

    .line 29
    :pswitch_5
    const/16 p0, 0xc

    .line 30
    .line 31
    return p0

    .line 32
    :pswitch_6
    const/16 p0, 0xb

    .line 33
    .line 34
    return p0

    .line 35
    :pswitch_7
    const/16 p0, 0xa

    .line 36
    .line 37
    return p0

    .line 38
    :pswitch_8
    const/16 p0, 0x9

    .line 39
    .line 40
    return p0

    .line 41
    :pswitch_9
    const/16 p0, 0x8

    .line 42
    .line 43
    return p0

    .line 44
    :pswitch_a
    const/4 p0, 0x7

    .line 45
    return p0

    .line 46
    :pswitch_b
    const/4 p0, 0x6

    .line 47
    return p0

    .line 48
    :pswitch_c
    const/4 p0, 0x5

    .line 49
    return p0

    .line 50
    :pswitch_d
    const/4 p0, 0x4

    .line 51
    return p0

    .line 52
    :pswitch_e
    const/4 p0, 0x3

    .line 53
    return p0

    .line 54
    :pswitch_f
    const/4 p0, 0x2

    .line 55
    return p0

    .line 56
    nop

    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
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
