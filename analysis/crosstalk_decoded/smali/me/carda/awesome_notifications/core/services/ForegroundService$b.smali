.class public Lme/carda/awesome_notifications/core/services/ForegroundService$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lme/carda/awesome_notifications/core/services/ForegroundService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final e:Lg9/l;

.field public final f:Lme/carda/awesome_notifications/core/enumerators/d;

.field public final g:Lme/carda/awesome_notifications/core/enumerators/c;


# direct methods
.method public constructor <init>(Lg9/l;Lme/carda/awesome_notifications/core/enumerators/d;Lme/carda/awesome_notifications/core/enumerators/c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lme/carda/awesome_notifications/core/services/ForegroundService$b;->e:Lg9/l;

    iput-object p2, p0, Lme/carda/awesome_notifications/core/services/ForegroundService$b;->f:Lme/carda/awesome_notifications/core/enumerators/d;

    iput-object p3, p0, Lme/carda/awesome_notifications/core/services/ForegroundService$b;->g:Lme/carda/awesome_notifications/core/enumerators/c;

    return-void
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "StartParameter{notification="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lme/carda/awesome_notifications/core/services/ForegroundService$b;->e:Lg9/l;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", startMode="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lme/carda/awesome_notifications/core/services/ForegroundService$b;->f:Lme/carda/awesome_notifications/core/enumerators/d;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", foregroundServiceType="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lme/carda/awesome_notifications/core/services/ForegroundService$b;->g:Lme/carda/awesome_notifications/core/enumerators/c;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
