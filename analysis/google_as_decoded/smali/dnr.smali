.class public final synthetic Ldnr;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Ldod;

.field public final synthetic b:Landroid/view/ViewGroup;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Ldod;Landroid/view/ViewGroup;I)V
    .locals 0

    .line 1
    iput p3, p0, Ldnr;->c:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ldnr;->a:Ldod;

    .line 7
    .line 8
    iput-object p2, p0, Ldnr;->b:Landroid/view/ViewGroup;

    .line 9
    .line 10
    return-void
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
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget v0, p0, Ldnr;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    if-eq v0, p1, :cond_0

    .line 7
    .line 8
    iget-object p1, p0, Ldnr;->b:Landroid/view/ViewGroup;

    .line 9
    .line 10
    iget-object p0, p0, Ldnr;->a:Ldod;

    .line 11
    .line 12
    invoke-static {p1}, Ldod;->n(Landroid/view/ViewGroup;)Landroid/widget/EditText;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p0, p1}, Ldod;->B(Landroid/widget/EditText;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object p1, p0, Ldnr;->b:Landroid/view/ViewGroup;

    .line 21
    .line 22
    iget-object p0, p0, Ldnr;->a:Ldod;

    .line 23
    .line 24
    invoke-static {p1}, Ldod;->n(Landroid/view/ViewGroup;)Landroid/widget/EditText;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p0, p1}, Ldod;->x(Landroid/widget/EditText;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    iget-object v0, p0, Ldnr;->b:Landroid/view/ViewGroup;

    .line 33
    .line 34
    invoke-static {v0}, Ldod;->n(Landroid/view/ViewGroup;)Landroid/widget/EditText;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast p1, Landroid/widget/Button;

    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/widget/Button;->getText()Ljava/lang/CharSequence;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    .line 49
    .line 50
    .line 51
    iget-object p0, p0, Ldnr;->a:Ldod;

    .line 52
    .line 53
    invoke-virtual {p0}, Ldod;->u()V

    .line 54
    .line 55
    .line 56
    iget-object p0, p0, Ldod;->g:Lcxc;

    .line 57
    .line 58
    invoke-interface {p0}, Lcxc;->m()V

    .line 59
    .line 60
    .line 61
    return-void
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
