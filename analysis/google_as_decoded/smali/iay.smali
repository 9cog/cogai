.class public final synthetic Liay;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field private final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Liba;Lhvs;ZI)V
    .locals 0

    .line 1
    iput p4, p0, Liay;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Liay;->b:Ljava/lang/Object;

    iput-object p2, p0, Liay;->c:Ljava/lang/Object;

    iput-boolean p3, p0, Liay;->a:Z

    return-void
.end method

.method public synthetic constructor <init>(Liba;ZLlzc;I)V
    .locals 0

    .line 2
    iput p4, p0, Liay;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Liay;->c:Ljava/lang/Object;

    iput-boolean p2, p0, Liay;->a:Z

    iput-object p3, p0, Liay;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 4

    .line 1
    iget v0, p0, Liay;->d:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Void;

    .line 6
    .line 7
    iget-object p1, p0, Liay;->c:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p1, Liba;

    .line 10
    .line 11
    iget-object v0, p1, Liba;->l:Lhuz;

    .line 12
    .line 13
    invoke-interface {v0}, Lhuz;->z()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p1, Liba;->c:Liet;

    .line 17
    .line 18
    const/16 v1, 0x407

    .line 19
    .line 20
    invoke-interface {v0, v1}, Liet;->k(I)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p1, Liba;->d:Lhzv;

    .line 24
    .line 25
    iget-object v0, p0, Liay;->b:Ljava/lang/Object;

    .line 26
    .line 27
    iget-boolean p0, p0, Liay;->a:Z

    .line 28
    .line 29
    iget-object v1, p1, Lhzv;->c:Lhzw;

    .line 30
    .line 31
    invoke-interface {v1}, Lhzw;->d()Lman;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    new-instance v2, Lhzb;

    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    invoke-direct {v2, p1, p0, v0, v3}, Lhzb;-><init>(Lhzv;ZLjava/lang/Object;I)V

    .line 39
    .line 40
    .line 41
    invoke-static {v2}, Lkwy;->c(Llzc;)Llzc;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {p1, v1, p0}, Lhzv;->q(Lman;Llzc;)Lman;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :cond_0
    check-cast p1, Ljava/lang/Void;

    .line 51
    .line 52
    iget-object p1, p0, Liay;->b:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p1, Liba;

    .line 55
    .line 56
    iget-object p1, p1, Liba;->d:Lhzv;

    .line 57
    .line 58
    iget-boolean v0, p0, Liay;->a:Z

    .line 59
    .line 60
    iget-object p0, p0, Liay;->c:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast p0, Lhvs;

    .line 63
    .line 64
    invoke-virtual {p1, p0, v0}, Lhzv;->g(Lhvs;Z)Lman;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    return-object p0
    .line 69
.end method
