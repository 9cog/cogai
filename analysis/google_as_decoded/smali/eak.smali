.class public final synthetic Leak;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Lmnu;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lmnu;I)V
    .locals 0

    .line 1
    iput p2, p0, Leak;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Leak;->a:Lmnu;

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
    .locals 2

    .line 1
    iget v0, p0, Leak;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p1, Lmyz;

    .line 6
    .line 7
    iget-object p0, p0, Leak;->a:Lmnu;

    .line 8
    .line 9
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 10
    .line 11
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lmns;->o()V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lmnu;->b:Lmnz;

    .line 21
    .line 22
    check-cast v0, Lmza;

    .line 23
    .line 24
    sget-object v1, Lmza;->a:Lmza;

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    iput-object p1, v0, Lmza;->e:Lmyz;

    .line 30
    .line 31
    iget p1, v0, Lmza;->b:I

    .line 32
    .line 33
    or-int/lit8 p1, p1, 0x4

    .line 34
    .line 35
    iput p1, v0, Lmza;->b:I

    .line 36
    .line 37
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    check-cast p0, Lmza;

    .line 42
    .line 43
    return-object p0

    .line 44
    :cond_1
    check-cast p1, Ljava/lang/Void;

    .line 45
    .line 46
    iget-object p0, p0, Leak;->a:Lmnu;

    .line 47
    .line 48
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    check-cast p0, Lmyz;

    .line 53
    .line 54
    return-object p0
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
