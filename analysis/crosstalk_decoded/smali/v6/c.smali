.class public final synthetic Lv6/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lv6/f;

.field public final synthetic f:Landroid/content/Context;

.field public final synthetic g:[Ljava/lang/String;

.field public final synthetic h:Landroid/os/Handler;

.field public final synthetic i:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(Lv6/f;Landroid/content/Context;[Ljava/lang/String;Landroid/os/Handler;Ljava/lang/Runnable;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv6/c;->e:Lv6/f;

    iput-object p2, p0, Lv6/c;->f:Landroid/content/Context;

    iput-object p3, p0, Lv6/c;->g:[Ljava/lang/String;

    iput-object p4, p0, Lv6/c;->h:Landroid/os/Handler;

    iput-object p5, p0, Lv6/c;->i:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget-object v0, p0, Lv6/c;->e:Lv6/f;

    iget-object v1, p0, Lv6/c;->f:Landroid/content/Context;

    iget-object v2, p0, Lv6/c;->g:[Ljava/lang/String;

    iget-object v3, p0, Lv6/c;->h:Landroid/os/Handler;

    iget-object v4, p0, Lv6/c;->i:Ljava/lang/Runnable;

    invoke-static {v0, v1, v2, v3, v4}, Lv6/f;->a(Lv6/f;Landroid/content/Context;[Ljava/lang/String;Landroid/os/Handler;Ljava/lang/Runnable;)V

    return-void
.end method
