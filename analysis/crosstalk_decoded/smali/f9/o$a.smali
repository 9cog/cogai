.class Lf9/o$a;
.super Ljava/util/ArrayList;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf9/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/ArrayList<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic e:Lf9/o;


# direct methods
.method constructor <init>(Lf9/o;)V
    .locals 0

    iput-object p1, p0, Lf9/o$a;->e:Lf9/o;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    sget-object p1, Lme/carda/awesome_notifications/core/enumerators/l;->Sound:Lme/carda/awesome_notifications/core/enumerators/l;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    sget-object p1, Lme/carda/awesome_notifications/core/enumerators/l;->CriticalAlert:Lme/carda/awesome_notifications/core/enumerators/l;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    sget-object p1, Lme/carda/awesome_notifications/core/enumerators/l;->OverrideDnD:Lme/carda/awesome_notifications/core/enumerators/l;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    return-void
.end method
