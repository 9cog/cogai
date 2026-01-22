.class public final synthetic Liff;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Lifh;


# direct methods
.method public synthetic constructor <init>(Lifh;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Liff;->a:Lifh;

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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Llws;

    .line 2
    .line 3
    sget-object v0, Llwq;->a:Llwq;

    .line 4
    .line 5
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 10
    .line 11
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lmns;->o()V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object p0, p0, Liff;->a:Lifh;

    .line 21
    .line 22
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 23
    .line 24
    check-cast v1, Llwq;

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    iput-object p1, v1, Llwq;->x:Llws;

    .line 30
    .line 31
    iget p1, v1, Llwq;->d:I

    .line 32
    .line 33
    const v2, 0x8000

    .line 34
    .line 35
    .line 36
    or-int/2addr p1, v2

    .line 37
    iput p1, v1, Llwq;->d:I

    .line 38
    .line 39
    iget-object p1, p0, Lifh;->a:Lhuz;

    .line 40
    .line 41
    invoke-interface {p1}, Lhuz;->b()I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    int-to-long v1, p1

    .line 46
    const/16 p1, 0x460

    .line 47
    .line 48
    invoke-virtual {p0, p1, v0, v1, v2}, Lifh;->s(ILmns;J)V

    .line 49
    .line 50
    .line 51
    const/4 p0, 0x0

    .line 52
    return-object p0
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
