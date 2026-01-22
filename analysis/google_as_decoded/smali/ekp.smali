.class public final synthetic Lekp;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Lekt;

.field public final synthetic b:Lekm;


# direct methods
.method public synthetic constructor <init>(Lekt;Lekm;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lekp;->a:Lekt;

    .line 5
    .line 6
    iput-object p2, p0, Lekp;->b:Lekm;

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
.method public final a(Ljava/lang/Object;)Lman;
    .locals 2

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    new-instance v0, Leks;

    .line 4
    .line 5
    invoke-direct {v0, p1}, Leks;-><init>(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lekp;->b:Lekm;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p1, v1}, Lekm;->d(I)Lman;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object p0, p0, Lekp;->a:Lekt;

    .line 16
    .line 17
    iget-object p0, p0, Lekt;->c:Ljava/util/concurrent/Executor;

    .line 18
    .line 19
    invoke-static {p1, v0, p0}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 20
    .line 21
    .line 22
    iget-object p0, v0, Leks;->a:Lmbc;

    .line 23
    .line 24
    return-object p0
    .line 25
.end method
