.class public final synthetic Lgtq;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lgtr;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lgtr;I)V
    .locals 0

    .line 1
    iput p2, p0, Lgtq;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lgtq;->a:Lgtr;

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
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget v0, p0, Lgtq;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Landroid/widget/Switch;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/widget/Switch;->isChecked()Z

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lgtq;->a:Lgtr;

    .line 11
    .line 12
    iget-object p0, p0, Lgtr;->C:Lgts;

    .line 13
    .line 14
    iget-object p0, p0, Lgts;->e:Lgtt;

    .line 15
    .line 16
    invoke-interface {p0}, Lgtt;->d()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object p0, p0, Lgtq;->a:Lgtr;

    .line 21
    .line 22
    iget-object p1, p0, Lgtr;->C:Lgts;

    .line 23
    .line 24
    iget-object p1, p1, Lgts;->e:Lgtt;

    .line 25
    .line 26
    iget-object v0, p0, Lgtr;->B:Lgsf;

    .line 27
    .line 28
    invoke-interface {p1, v0}, Lgtt;->c(Lgsf;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lgtr;->C:Lgts;

    .line 32
    .line 33
    iget p1, p1, Lgts;->f:I

    .line 34
    .line 35
    const/4 v0, 0x5

    .line 36
    if-ne p1, v0, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0}, Lgtr;->D()V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lgtr;->C:Lgts;

    .line 42
    .line 43
    invoke-virtual {p0}, Llk;->b()I

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    invoke-virtual {p1, p0}, Lkp;->p(I)V

    .line 48
    .line 49
    .line 50
    :cond_1
    return-void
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
