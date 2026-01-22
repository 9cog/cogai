.class final Lkov;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# instance fields
.field final synthetic a:Lkox;


# direct methods
.method public constructor <init>(Lkox;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lkov;->a:Lkox;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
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
.method public final onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 7

    .line 1
    const/4 p1, 0x0

    .line 2
    if-gez p3, :cond_1

    .line 3
    .line 4
    iget-object v0, p0, Lkov;->a:Lkox;

    .line 5
    .line 6
    iget-object v0, v0, Lkox;->a:Lke;

    .line 7
    .line 8
    invoke-virtual {v0}, Lke;->u()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    move-object v0, p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, v0, Lke;->e:Lje;

    .line 17
    .line 18
    invoke-virtual {v0}, Lje;->getSelectedItem()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    iget-object v0, p0, Lkov;->a:Lkox;

    .line 24
    .line 25
    invoke-virtual {v0}, Lkox;->getAdapter()Landroid/widget/ListAdapter;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-interface {v0, p3}, Landroid/widget/ListAdapter;->getItem(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :goto_0
    iget-object v1, p0, Lkov;->a:Lkox;

    .line 34
    .line 35
    invoke-static {v1, v0}, Lkox;->a(Lkox;Ljava/lang/Object;)Ljava/lang/CharSequence;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const/4 v2, 0x0

    .line 40
    invoke-virtual {v1, v0, v2}, Lkox;->setText(Ljava/lang/CharSequence;Z)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lkov;->a:Lkox;

    .line 44
    .line 45
    invoke-virtual {v0}, Lkox;->getOnItemClickListener()Landroid/widget/AdapterView$OnItemClickListener;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    if-eqz v1, :cond_6

    .line 50
    .line 51
    if-eqz p2, :cond_3

    .line 52
    .line 53
    if-gez p3, :cond_2

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    :goto_1
    move-object v3, p2

    .line 57
    move v4, p3

    .line 58
    move-wide v5, p4

    .line 59
    goto :goto_4

    .line 60
    :cond_3
    :goto_2
    iget-object p2, p0, Lkov;->a:Lkox;

    .line 61
    .line 62
    iget-object p2, p2, Lkox;->a:Lke;

    .line 63
    .line 64
    invoke-virtual {p2}, Lke;->u()Z

    .line 65
    .line 66
    .line 67
    move-result p3

    .line 68
    if-nez p3, :cond_4

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_4
    iget-object p1, p2, Lke;->e:Lje;

    .line 72
    .line 73
    invoke-virtual {p1}, Lje;->getSelectedView()Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    :goto_3
    move-object p2, p1

    .line 78
    iget-object p1, p0, Lkov;->a:Lkox;

    .line 79
    .line 80
    iget-object p1, p1, Lkox;->a:Lke;

    .line 81
    .line 82
    invoke-virtual {p1}, Lke;->o()I

    .line 83
    .line 84
    .line 85
    move-result p3

    .line 86
    invoke-virtual {p1}, Lke;->u()Z

    .line 87
    .line 88
    .line 89
    move-result p4

    .line 90
    if-nez p4, :cond_5

    .line 91
    .line 92
    const-wide/high16 p4, -0x8000000000000000L

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_5
    iget-object p1, p1, Lke;->e:Lje;

    .line 96
    .line 97
    invoke-virtual {p1}, Lje;->getSelectedItemId()J

    .line 98
    .line 99
    .line 100
    move-result-wide p4

    .line 101
    goto :goto_1

    .line 102
    :goto_4
    iget-object p1, p0, Lkov;->a:Lkox;

    .line 103
    .line 104
    iget-object p1, p1, Lkox;->a:Lke;

    .line 105
    .line 106
    iget-object v2, p1, Lke;->e:Lje;

    .line 107
    .line 108
    invoke-interface/range {v1 .. v6}, Landroid/widget/AdapterView$OnItemClickListener;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 109
    .line 110
    .line 111
    :cond_6
    iget-object p0, p0, Lkov;->a:Lkox;

    .line 112
    .line 113
    iget-object p0, p0, Lkox;->a:Lke;

    .line 114
    .line 115
    invoke-virtual {p0}, Lke;->k()V

    .line 116
    .line 117
    .line 118
    return-void
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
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
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
.end method
