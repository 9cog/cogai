.class public final synthetic Lcig;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Lcin;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcin;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcig;->a:Lcin;

    .line 5
    .line 6
    iput p2, p0, Lcig;->b:I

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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lcix;

    .line 2
    .line 3
    iget-boolean v0, p1, Lcix;->a:Z

    .line 4
    .line 5
    iget-object v1, p0, Lcig;->a:Lcin;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object p0, v1, Lcin;->e:Lcot;

    .line 11
    .line 12
    iget-object p1, p1, Lcix;->b:Lj$/util/Optional;

    .line 13
    .line 14
    invoke-interface {p0, v2, p1}, Lcot;->d(ZLj$/util/Optional;)V

    .line 15
    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    iget p0, p0, Lcig;->b:I

    .line 19
    .line 20
    const/4 p1, 0x3

    .line 21
    if-eq p0, p1, :cond_3

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    if-ne p0, p1, :cond_1

    .line 25
    .line 26
    move v2, p1

    .line 27
    :cond_1
    iget-object v0, v1, Lcin;->e:Lcot;

    .line 28
    .line 29
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 30
    .line 31
    if-eq p0, p1, :cond_2

    .line 32
    .line 33
    const-string p0, "DISABLE"

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const-string p0, "ENABLE"

    .line 37
    .line 38
    :goto_0
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    const-string p1, "volume control behavior is: %s"

    .line 43
    .line 44
    invoke-static {v1, p1, p0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-static {p0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-interface {v0, v2, p0}, Lcot;->d(ZLj$/util/Optional;)V

    .line 53
    .line 54
    .line 55
    :cond_3
    :goto_1
    const/4 p0, 0x0

    .line 56
    return-object p0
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
