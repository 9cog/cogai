.class Lme/carda/awesome_notifications/core/services/ForegroundService$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly8/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lme/carda/awesome_notifications/core/services/ForegroundService;->onStartCommand(Landroid/content/Intent;II)I
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:I

.field final synthetic b:Lme/carda/awesome_notifications/core/services/ForegroundService;


# direct methods
.method constructor <init>(Lme/carda/awesome_notifications/core/services/ForegroundService;I)V
    .locals 0

    iput-object p1, p0, Lme/carda/awesome_notifications/core/services/ForegroundService$a;->b:Lme/carda/awesome_notifications/core/services/ForegroundService;

    iput p2, p0, Lme/carda/awesome_notifications/core/services/ForegroundService$a;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(ZLb9/a;)V
    .locals 0

    if-nez p1, :cond_0

    invoke-static {}, Lme/carda/awesome_notifications/core/services/ForegroundService;->a()Ljava/util/Map;

    move-result-object p1

    iget p2, p0, Lme/carda/awesome_notifications/core/services/ForegroundService$a;->a:I

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {p1, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method
