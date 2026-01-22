.class public Landroidx/media/app/c;
.super Landroidx/core/app/w$i;
.source "SourceFile"


# instance fields
.field e:[I

.field f:Landroid/support/v4/media/session/MediaSessionCompat$Token;

.field g:Ljava/lang/CharSequence;

.field h:I

.field i:Landroid/app/PendingIntent;

.field j:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Landroidx/core/app/w$i;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/media/app/c;->e:[I

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/media/app/c;->j:Z

    return-void
.end method


# virtual methods
.method public b(Landroidx/core/app/v;)V
    .locals 5

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    invoke-interface {p1}, Landroidx/core/app/v;->a()Landroid/app/Notification$Builder;

    move-result-object p1

    if-lt v0, v1, :cond_0

    invoke-static {}, Landroidx/media/app/a;->a()Landroid/app/Notification$MediaStyle;

    move-result-object v0

    iget-object v1, p0, Landroidx/media/app/c;->g:Ljava/lang/CharSequence;

    iget v2, p0, Landroidx/media/app/c;->h:I

    iget-object v3, p0, Landroidx/media/app/c;->i:Landroid/app/PendingIntent;

    iget-boolean v4, p0, Landroidx/media/app/c;->j:Z

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    invoke-static {v0, v1, v2, v3, v4}, Landroidx/media/app/b;->a(Landroid/app/Notification$MediaStyle;Ljava/lang/CharSequence;ILandroid/app/PendingIntent;Ljava/lang/Boolean;)Landroid/app/Notification$MediaStyle;

    move-result-object v0

    iget-object v1, p0, Landroidx/media/app/c;->e:[I

    iget-object v2, p0, Landroidx/media/app/c;->f:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    invoke-static {v0, v1, v2}, Landroidx/media/app/a;->b(Landroid/app/Notification$MediaStyle;[ILandroid/support/v4/media/session/MediaSessionCompat$Token;)Landroid/app/Notification$MediaStyle;

    move-result-object v0

    :goto_0
    invoke-static {p1, v0}, Landroidx/media/app/a;->d(Landroid/app/Notification$Builder;Landroid/app/Notification$MediaStyle;)V

    goto :goto_1

    :cond_0
    invoke-static {}, Landroidx/media/app/a;->a()Landroid/app/Notification$MediaStyle;

    move-result-object v0

    iget-object v1, p0, Landroidx/media/app/c;->e:[I

    iget-object v2, p0, Landroidx/media/app/c;->f:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    invoke-static {v0, v1, v2}, Landroidx/media/app/a;->b(Landroid/app/Notification$MediaStyle;[ILandroid/support/v4/media/session/MediaSessionCompat$Token;)Landroid/app/Notification$MediaStyle;

    move-result-object v0

    goto :goto_0

    :goto_1
    return-void
.end method

.method public d(Landroidx/core/app/v;)Landroid/widget/RemoteViews;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public e(Landroidx/core/app/v;)Landroid/widget/RemoteViews;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public h(Landroid/support/v4/media/session/MediaSessionCompat$Token;)Landroidx/media/app/c;
    .locals 0

    iput-object p1, p0, Landroidx/media/app/c;->f:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    return-object p0
.end method

.method public varargs i([I)Landroidx/media/app/c;
    .locals 0

    iput-object p1, p0, Landroidx/media/app/c;->e:[I

    return-object p0
.end method

.method public j(Z)Landroidx/media/app/c;
    .locals 0

    return-object p0
.end method
