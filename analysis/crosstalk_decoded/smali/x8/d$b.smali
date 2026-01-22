.class synthetic Lx8/d$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx8/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1008
    name = null
.end annotation


# static fields
.field static final synthetic a:[I

.field static final synthetic b:[I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    invoke-static {}, Lme/carda/awesome_notifications/core/enumerators/h;->values()[Lme/carda/awesome_notifications/core/enumerators/h;

    move-result-object v0

    array-length v0, v0

    new-array v0, v0, [I

    sput-object v0, Lx8/d$b;->b:[I

    const/4 v1, 0x1

    :try_start_0
    sget-object v2, Lme/carda/awesome_notifications/core/enumerators/h;->Alarm:Lme/carda/awesome_notifications/core/enumerators/h;

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aput v1, v0, v2
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    const/4 v0, 0x2

    :try_start_1
    sget-object v2, Lx8/d$b;->b:[I

    sget-object v3, Lme/carda/awesome_notifications/core/enumerators/h;->Call:Lme/carda/awesome_notifications/core/enumerators/h;

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    aput v0, v2, v3
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    invoke-static {}, Lme/carda/awesome_notifications/core/enumerators/j;->values()[Lme/carda/awesome_notifications/core/enumerators/j;

    move-result-object v2

    array-length v2, v2

    new-array v2, v2, [I

    sput-object v2, Lx8/d$b;->a:[I

    :try_start_2
    sget-object v3, Lme/carda/awesome_notifications/core/enumerators/j;->Inbox:Lme/carda/awesome_notifications/core/enumerators/j;

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    aput v1, v2, v3
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    :catch_2
    :try_start_3
    sget-object v1, Lx8/d$b;->a:[I

    sget-object v2, Lme/carda/awesome_notifications/core/enumerators/j;->BigText:Lme/carda/awesome_notifications/core/enumerators/j;

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aput v0, v1, v2
    :try_end_3
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3 .. :try_end_3} :catch_3

    :catch_3
    :try_start_4
    sget-object v0, Lx8/d$b;->a:[I

    sget-object v1, Lme/carda/awesome_notifications/core/enumerators/j;->BigPicture:Lme/carda/awesome_notifications/core/enumerators/j;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x3

    aput v2, v0, v1
    :try_end_4
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4 .. :try_end_4} :catch_4

    :catch_4
    :try_start_5
    sget-object v0, Lx8/d$b;->a:[I

    sget-object v1, Lme/carda/awesome_notifications/core/enumerators/j;->ProgressBar:Lme/carda/awesome_notifications/core/enumerators/j;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x4

    aput v2, v0, v1
    :try_end_5
    .catch Ljava/lang/NoSuchFieldError; {:try_start_5 .. :try_end_5} :catch_5

    :catch_5
    :try_start_6
    sget-object v0, Lx8/d$b;->a:[I

    sget-object v1, Lme/carda/awesome_notifications/core/enumerators/j;->MediaPlayer:Lme/carda/awesome_notifications/core/enumerators/j;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x5

    aput v2, v0, v1
    :try_end_6
    .catch Ljava/lang/NoSuchFieldError; {:try_start_6 .. :try_end_6} :catch_6

    :catch_6
    :try_start_7
    sget-object v0, Lx8/d$b;->a:[I

    sget-object v1, Lme/carda/awesome_notifications/core/enumerators/j;->Default:Lme/carda/awesome_notifications/core/enumerators/j;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x6

    aput v2, v0, v1
    :try_end_7
    .catch Ljava/lang/NoSuchFieldError; {:try_start_7 .. :try_end_7} :catch_7

    :catch_7
    :try_start_8
    sget-object v0, Lx8/d$b;->a:[I

    sget-object v1, Lme/carda/awesome_notifications/core/enumerators/j;->Messaging:Lme/carda/awesome_notifications/core/enumerators/j;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x7

    aput v2, v0, v1
    :try_end_8
    .catch Ljava/lang/NoSuchFieldError; {:try_start_8 .. :try_end_8} :catch_8

    :catch_8
    :try_start_9
    sget-object v0, Lx8/d$b;->a:[I

    sget-object v1, Lme/carda/awesome_notifications/core/enumerators/j;->MessagingGroup:Lme/carda/awesome_notifications/core/enumerators/j;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/16 v2, 0x8

    aput v2, v0, v1
    :try_end_9
    .catch Ljava/lang/NoSuchFieldError; {:try_start_9 .. :try_end_9} :catch_9

    :catch_9
    return-void
.end method
