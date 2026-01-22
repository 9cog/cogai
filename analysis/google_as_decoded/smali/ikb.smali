.class public final synthetic Likb;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lihn;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field private final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Lily;Lino;Ljava/lang/String;II)V
    .locals 0

    .line 1
    iput p5, p0, Likb;->e:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Likb;->c:Ljava/lang/Object;

    iput-object p2, p0, Likb;->d:Ljava/lang/Object;

    iput-object p3, p0, Likb;->a:Ljava/lang/String;

    iput p4, p0, Likb;->b:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;ILjava/lang/String;Liiv;I)V
    .locals 0

    .line 2
    iput p5, p0, Likb;->e:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Likb;->d:Ljava/lang/Object;

    iput p2, p0, Likb;->b:I

    iput-object p3, p0, Likb;->a:Ljava/lang/String;

    iput-object p4, p0, Likb;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget v0, p0, Likb;->e:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Liki;

    .line 6
    .line 7
    iget v0, p0, Likb;->b:I

    .line 8
    .line 9
    iget-object v1, p0, Likb;->d:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v1, Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v1, v0}, Linc;->c(Ljava/lang/String;I)Linc;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Likb;->c:Ljava/lang/Object;

    .line 18
    .line 19
    iget-object p0, p0, Likb;->a:Ljava/lang/String;

    .line 20
    .line 21
    check-cast v1, Ljava/lang/Throwable;

    .line 22
    .line 23
    invoke-interface {p1, v0, p0, v1}, Liki;->l(Linc;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    iget v0, p0, Likb;->b:I

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    if-ne v0, v1, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v1, 0x0

    .line 34
    :goto_0
    check-cast p1, Liki;

    .line 35
    .line 36
    iget-object v0, p0, Likb;->d:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v0, Lino;

    .line 39
    .line 40
    invoke-virtual {v0}, Lino;->e()Linc;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v2, p0, Likb;->a:Ljava/lang/String;

    .line 45
    .line 46
    iget-object p0, p0, Likb;->c:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p0, Lily;

    .line 49
    .line 50
    invoke-interface {p1, p0, v0, v2, v1}, Liki;->m(Lily;Linc;Ljava/lang/String;Z)V

    .line 51
    .line 52
    .line 53
    return-void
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
