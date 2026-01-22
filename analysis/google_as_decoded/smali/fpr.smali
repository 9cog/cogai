.class public final Lfpr;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final synthetic a:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "com.google.android.apps.maps"

    .line 2
    .line 3
    const-string v1, "com.google.android.dialer"

    .line 4
    .line 5
    invoke-static {v0, v1}, Llhz;->J(Ljava/lang/Object;Ljava/lang/Object;)Llhz;

    .line 6
    .line 7
    .line 8
    sget-object v0, Llmi;->a:Llmi;

    .line 9
    .line 10
    new-instance v0, Llhx;

    .line 11
    .line 12
    invoke-direct {v0}, Llhx;-><init>()V

    .line 13
    .line 14
    .line 15
    sget-object v1, Ldyr;->a:Llhz;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Llhx;->i(Ljava/lang/Iterable;)V

    .line 18
    .line 19
    .line 20
    const-string v1, "com.google.android.keep"

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Llhx;->j(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Llhx;->g()Llhz;

    .line 26
    .line 27
    .line 28
    new-instance v0, Llgu;

    .line 29
    .line 30
    invoke-direct {v0}, Llgu;-><init>()V

    .line 31
    .line 32
    .line 33
    sget-object v1, Lmfa;->b:Lmfa;

    .line 34
    .line 35
    const/4 v2, 0x1

    .line 36
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v0, v1, v2}, Llgu;->h(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    sget-object v1, Lmfa;->d:Lmfa;

    .line 44
    .line 45
    const/4 v2, 0x2

    .line 46
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v0, v1, v2}, Llgu;->h(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Llgu;->b()Llgy;

    .line 54
    .line 55
    .line 56
    return-void
    .line 57
    .line 58
    .line 59
.end method

.method public static a(I)Z
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    if-eq p0, v0, :cond_1

    .line 3
    .line 4
    const/4 v0, 0x5

    .line 5
    if-ne p0, v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0

    .line 10
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 11
    return p0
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
