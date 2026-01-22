.class public final synthetic Lcrv;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzb;


# instance fields
.field public final synthetic a:Lcsh;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcsh;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcrv;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcrv;->a:Lcsh;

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
.method public final a()Lman;
    .locals 2

    .line 1
    iget v0, p0, Lcrv;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    iget-object p0, p0, Lcrv;->a:Lcsh;

    .line 7
    .line 8
    iget-object p0, p0, Lcsh;->j:Lfhq;

    .line 9
    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    sget-object v0, Lcre;->a:Lcre;

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lfhq;->d(Lcre;)Lman;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_0
    sget-object v0, Lcre;->b:Lcre;

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lfhq;->d(Lcre;)Lman;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_1
    iget-object p0, p0, Lcrv;->a:Lcsh;

    .line 27
    .line 28
    iget-object p0, p0, Lcsh;->j:Lfhq;

    .line 29
    .line 30
    sget-object v0, Lcre;->a:Lcre;

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Lfhq;->d(Lcre;)Lman;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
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
.end method
