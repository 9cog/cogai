.class public final Letp;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# instance fields
.field final synthetic a:Letr;

.field final synthetic b:Ljava/util/List;


# direct methods
.method public constructor <init>(Letr;Ljava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Letp;->a:Letr;

    .line 2
    .line 3
    iput-object p2, p0, Letp;->b:Ljava/util/List;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Logp;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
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
.method public final bridge synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lbdx;

    .line 2
    .line 3
    const-string v0, "_connection"

    .line 4
    .line 5
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Letp;->a:Letr;

    .line 9
    .line 10
    iget-object v0, v0, Letr;->b:Lafp;

    .line 11
    .line 12
    iget-object p0, p0, Letp;->b:Ljava/util/List;

    .line 13
    .line 14
    invoke-virtual {v0, p1, p0}, Lafp;->c(Lbdx;Ljava/lang/Iterable;)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Locn;->a:Locn;

    .line 18
    .line 19
    return-object p0
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
