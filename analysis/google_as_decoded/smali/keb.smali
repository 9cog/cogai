.class public final synthetic Lkeb;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field private final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lkeh;Landroid/widget/LinearLayout;Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput p4, p0, Lkeb;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lkeb;->b:Ljava/lang/Object;

    iput-object p2, p0, Lkeb;->c:Ljava/lang/Object;

    iput-object p3, p0, Lkeb;->a:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lkeh;Ljava/lang/Object;Ljava/lang/String;I)V
    .locals 0

    .line 2
    iput p4, p0, Lkeb;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lkeb;->c:Ljava/lang/Object;

    iput-object p2, p0, Lkeb;->b:Ljava/lang/Object;

    iput-object p3, p0, Lkeb;->a:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget v0, p0, Lkeb;->d:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq v0, v2, :cond_1

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    if-eq v0, v2, :cond_0

    .line 11
    .line 12
    new-instance p1, Lkcs;

    .line 13
    .line 14
    invoke-direct {p1}, Lkcs;-><init>()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lkeb;->b:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Lkdl;

    .line 20
    .line 21
    iput-object v1, v0, Lkdl;->c:Lkdk;

    .line 22
    .line 23
    iget-object p0, p0, Lkeb;->c:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p0, Lkeh;

    .line 26
    .line 27
    iget-object v0, p0, Lkeh;->d:Landroid/content/Context;

    .line 28
    .line 29
    iget-object v1, p0, Lkeh;->k:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v2, p0, Lkeh;->h:Lmxc;

    .line 32
    .line 33
    iget-object v3, p0, Lkeh;->f:Lmwn;

    .line 34
    .line 35
    invoke-static {v3}, Lkcu;->l(Lmwn;)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    invoke-virtual {p0, v0, v1, v2, v3}, Lkeh;->j(Landroid/content/Context;Ljava/lang/String;Lmxc;Z)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lkeh;->b:Lkeg;

    .line 43
    .line 44
    invoke-interface {v0}, Lkeg;->dismissAllowingStateLoss()V

    .line 45
    .line 46
    .line 47
    iget-object p0, p0, Lkeh;->d:Landroid/content/Context;

    .line 48
    .line 49
    invoke-static {p1, p0}, Lkgj;->h(Lkcs;Landroid/content/Context;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_0
    new-instance v0, Lkcs;

    .line 54
    .line 55
    invoke-direct {v0}, Lkcs;-><init>()V

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, Lkeb;->b:Ljava/lang/Object;

    .line 59
    .line 60
    invoke-interface {v1, p1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 61
    .line 62
    .line 63
    iget-object p0, p0, Lkeb;->c:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p0, Lkeh;

    .line 66
    .line 67
    iget-object p0, p0, Lkeh;->d:Landroid/content/Context;

    .line 68
    .line 69
    invoke-static {v0, p0}, Lkgj;->i(Lkcs;Landroid/content/Context;)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_1
    new-instance p1, Lkcs;

    .line 74
    .line 75
    invoke-direct {p1}, Lkcs;-><init>()V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, Lkeb;->c:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v0, Lkff;

    .line 81
    .line 82
    iput-object v1, v0, Lkff;->a:Lkfe;

    .line 83
    .line 84
    iget-object p0, p0, Lkeb;->b:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast p0, Lkeh;

    .line 87
    .line 88
    iget-object v0, p0, Lkeh;->d:Landroid/content/Context;

    .line 89
    .line 90
    iget-object v1, p0, Lkeh;->k:Ljava/lang/String;

    .line 91
    .line 92
    iget-object v2, p0, Lkeh;->h:Lmxc;

    .line 93
    .line 94
    iget-object v3, p0, Lkeh;->f:Lmwn;

    .line 95
    .line 96
    invoke-static {v3}, Lkcu;->l(Lmwn;)Z

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    invoke-virtual {p0, v0, v1, v2, v3}, Lkeh;->j(Landroid/content/Context;Ljava/lang/String;Lmxc;Z)V

    .line 101
    .line 102
    .line 103
    iget-object v0, p0, Lkeh;->b:Lkeg;

    .line 104
    .line 105
    invoke-interface {v0}, Lkeg;->dismissAllowingStateLoss()V

    .line 106
    .line 107
    .line 108
    iget-object p0, p0, Lkeh;->d:Landroid/content/Context;

    .line 109
    .line 110
    invoke-static {p1, p0}, Lkgj;->h(Lkcs;Landroid/content/Context;)V

    .line 111
    .line 112
    .line 113
    return-void

    .line 114
    :cond_2
    new-instance p1, Lkcs;

    .line 115
    .line 116
    invoke-direct {p1}, Lkcs;-><init>()V

    .line 117
    .line 118
    .line 119
    iget-object v0, p0, Lkeb;->c:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v0, Lket;

    .line 122
    .line 123
    iput-object v1, v0, Lket;->a:Lkes;

    .line 124
    .line 125
    iget-object p0, p0, Lkeb;->b:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast p0, Lkeh;

    .line 128
    .line 129
    iget-object v0, p0, Lkeh;->d:Landroid/content/Context;

    .line 130
    .line 131
    iget-object v1, p0, Lkeh;->k:Ljava/lang/String;

    .line 132
    .line 133
    iget-object v2, p0, Lkeh;->h:Lmxc;

    .line 134
    .line 135
    iget-object v3, p0, Lkeh;->f:Lmwn;

    .line 136
    .line 137
    invoke-static {v3}, Lkcu;->l(Lmwn;)Z

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    invoke-virtual {p0, v0, v1, v2, v3}, Lkeh;->j(Landroid/content/Context;Ljava/lang/String;Lmxc;Z)V

    .line 142
    .line 143
    .line 144
    iget-object v0, p0, Lkeh;->b:Lkeg;

    .line 145
    .line 146
    invoke-interface {v0}, Lkeg;->dismissAllowingStateLoss()V

    .line 147
    .line 148
    .line 149
    iget-object p0, p0, Lkeh;->d:Landroid/content/Context;

    .line 150
    .line 151
    invoke-static {p1, p0}, Lkgj;->h(Lkcs;Landroid/content/Context;)V

    .line 152
    .line 153
    .line 154
    return-void
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method
